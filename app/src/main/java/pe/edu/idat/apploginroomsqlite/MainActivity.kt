package pe.edu.idat.apploginroomsqlite

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import pe.edu.idat.apploginroomsqlite.databinding.ActivityMainBinding
import pe.edu.idat.apploginroomsqlite.db.PersonaRoomDatabase

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        obtenerUsuarioLogueado()
    }

    private fun obtenerUsuarioLogueado(){
        val db = PersonaRoomDatabase.getDatabase(applicationContext)
        db.personaDao().obtener().observe(this, Observer {
            persona ->
            if(persona != null){
                binding.tvnombre.text = persona.nombres
                binding.tvapellido.text = persona.apellidos
                binding.tvemail.text = persona.email
            }
        })
    }
}