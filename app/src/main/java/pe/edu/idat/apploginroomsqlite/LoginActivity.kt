package pe.edu.idat.apploginroomsqlite

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import pe.edu.idat.apploginroomsqlite.databinding.ActivityLoginBinding
import pe.edu.idat.apploginroomsqlite.databinding.ActivityMainBinding
import pe.edu.idat.apploginroomsqlite.db.PersonaRoomDatabase
import pe.edu.idat.apploginroomsqlite.db.entity.PersonaEntity
import pe.edu.idat.apploginroomsqlite.retrofit.ClienteRetrofit
import pe.edu.idat.apploginroomsqlite.retrofit.request.LoginRequest
import pe.edu.idat.apploginroomsqlite.retrofit.response.LoginResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity(), View.OnClickListener  {

    private lateinit var binding: ActivityLoginBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnlogin.setOnClickListener(this)
    }

    override fun onClick(p0: View?) {
        login()
    }

    private fun login(){
        val request: Call<LoginResponse> =
            ClienteRetrofit.retrofitPatitasService
                .autenticacion(LoginRequest(
                    binding.etusuario.text.toString(),
                    binding.etpassword.text.toString()
                ))
        request.enqueue(object : Callback<LoginResponse>{
            override fun onResponse(
                call: Call<LoginResponse?>,
                response: Response<LoginResponse?>
            ) {
                val loginResponse = response.body()!!
                if(loginResponse.rpta){
                    val persona = PersonaEntity(
                        loginResponse.idpersona,
                        loginResponse.nombres,
                        loginResponse.apellidos,
                        loginResponse.email,
                        loginResponse.celular)
                    Thread{
                        val db = PersonaRoomDatabase
                            .getDatabase(applicationContext)
                        db.personaDao().eliminarTodo()
                        db.personaDao().insertar(persona)
                        runOnUiThread {
                            startActivity(Intent(
                                applicationContext,
                                MainActivity::class.java))
                        }
                    }.start()

                }else{
                    Toast.makeText(applicationContext,
                        "Usuario y/o password incorrecto",
                        Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(
                call: Call<LoginResponse?>,
                t: Throwable
            ) {

            }

        })
    }
}