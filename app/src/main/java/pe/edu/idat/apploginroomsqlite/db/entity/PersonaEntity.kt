package pe.edu.idat.apploginroomsqlite.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
//create table persona (id int, nombres varchar(50)....)
@Entity(tableName = "persona")
data class PersonaEntity(
    @PrimaryKey
    val id: String,
    val nombres: String,
    val apellidos: String,
    val email: String,
    val celular: String
)
