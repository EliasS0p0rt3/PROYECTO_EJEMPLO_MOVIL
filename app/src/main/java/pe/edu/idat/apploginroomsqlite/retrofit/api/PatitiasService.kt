package pe.edu.idat.apploginroomsqlite.retrofit.api

import pe.edu.idat.apploginroomsqlite.retrofit.request.LoginRequest
import pe.edu.idat.apploginroomsqlite.retrofit.response.LoginResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface PatitiasService {

    @POST("login.php")
    fun autenticacion(@Body loginRequest: LoginRequest)
    : Call<LoginResponse>
}