package pe.edu.idat.apploginroomsqlite.db.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import pe.edu.idat.apploginroomsqlite.db.entity.PersonaEntity

@Dao
interface PersonaDao {
    // insert into persona values (.....)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertar(persona : PersonaEntity)
    @Update
    fun actualizar(persona: PersonaEntity)
    @Query("DELETE FROM persona")
    fun eliminarTodo()
    @Query("SELECT * FROM persona LIMIT 1")
    fun obtener(): LiveData<PersonaEntity>

}