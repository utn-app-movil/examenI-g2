package cr.ac.utn.examenI

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import cr.ac.utn.examenI.data.local.AppDatabase
import cr.ac.utn.examenI.data.local.CantonEntity
import cr.ac.utn.examenI.data.local.DistrictEntity
import cr.ac.utn.examenI.data.local.MasterCatalogEntity
import cr.ac.utn.examenI.data.local.ProvinceEntity
import cr.ac.utn.examenI.data.local.UserSessionEntity
import cr.ac.utn.examenI.data.remote.ApiClient
import cr.ac.utn.examenI.data.remote.AuthApiService
import cr.ac.utn.examenI.data.remote.LoginRequest
import cr.ac.utn.examenI.data.remote.TerritoryApiService
import cr.ac.utn.examenI.util.util
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {

    private lateinit var txtUsername: EditText
    private lateinit var txtPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var pbLoading: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtUsername = findViewById(R.id.txtUsername)
        txtPassword = findViewById(R.id.txtPassword)
        btnLogin = findViewById(R.id.btnLogin)
        pbLoading = findViewById(R.id.pbLoading)

        btnLogin.setOnClickListener { doLogin() }
    }

    private fun doLogin() {
        val username = txtUsername.text.toString().trim()
        val password = txtPassword.text.toString().trim()

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese usuario y contraseña.", Toast.LENGTH_SHORT).show()
            return
        }

        pbLoading.visibility = View.VISIBLE
        btnLogin.isEnabled = false

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val authService = ApiClient.createService(AuthApiService::class.java)
                val response = authService.login(LoginRequest(username, password))

                if (response.isSuccessful && response.body() != null) {
                    val loginRes = response.body()!!
                    val db = AppDatabase.getInstance(applicationContext)

                    val session = UserSessionEntity(
                        token = loginRes.token,
                        userId = loginRes.user.id,
                        name = loginRes.user.name,
                        email = loginRes.user.email,
                        role = loginRes.user.role
                    )
                    db.userSessionDao().saveSession(session)

                    loginRes.catalogs?.currencies?.let { currencies ->
                        val catalogEntities = currencies.map {
                            MasterCatalogEntity(
                                code = it.code,
                                category = "MONEDA",
                                description = "Tasa de cambio: ${it.rate}",
                                numericValue = it.rate
                            )
                        }
                        db.masterCatalogDao().upsertAll(catalogEntities)
                    }

                    try {
                        val territoryService = ApiClient.createService(TerritoryApiService::class.java)
                        val territoryRes = territoryService.getTerritoryHierarchy()
                        if (territoryRes.isSuccessful && territoryRes.body() != null) {
                            val provinces = territoryRes.body()!!
                            val provinceEntities = mutableListOf<ProvinceEntity>()
                            val cantonEntities = mutableListOf<CantonEntity>()
                            val districtEntities = mutableListOf<DistrictEntity>()

                            for (p in provinces) {
                                provinceEntities.add(ProvinceEntity(p.id, p.name))
                                p.cantons?.forEach { c ->
                                    cantonEntities.add(CantonEntity(c.id, p.id, c.name))
                                    c.districts?.forEach { d ->
                                        districtEntities.add(DistrictEntity(d.id, c.id, d.name))
                                    }
                                }
                            }
                            db.territoryDao().upsertProvinces(provinceEntities)
                            db.territoryDao().upsertCantons(cantonEntities)
                            db.territoryDao().upsertDistricts(districtEntities)
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }

                    withContext(Dispatchers.Main) {
                        pbLoading.visibility = View.GONE
                        btnLogin.isEnabled = true
                        Toast.makeText(this@LoginActivity, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show()
                        util.openActivity(this@LoginActivity, MainActivity::class.java)
                        finish()
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        pbLoading.visibility = View.GONE
                        btnLogin.isEnabled = true
                        Toast.makeText(this@LoginActivity, "Credenciales incorrectas o error de conexión.", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    pbLoading.visibility = View.GONE
                    btnLogin.isEnabled = true
                    Toast.makeText(this@LoginActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
