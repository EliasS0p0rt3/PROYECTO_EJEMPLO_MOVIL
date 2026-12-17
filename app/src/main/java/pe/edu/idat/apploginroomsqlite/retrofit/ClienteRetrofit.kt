package pe.edu.idat.apploginroomsqlite.retrofit


import okhttp3.OkHttpClient
import pe.edu.idat.apploginroomsqlite.retrofit.api.PatitiasService
import pe.edu.idat.apploginroomsqlite.util.Constantes
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


object ClienteRetrofit {

    private var okHttpClient = OkHttpClient.Builder()
        .connectTimeout(1, TimeUnit.MINUTES)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private fun buildRetrofit() = Retrofit.Builder()
        .baseUrl(Constantes.URL_API_BASE)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitPatitasService : PatitiasService by lazy {
        buildRetrofit().create(PatitiasService::class.java)
    }


}