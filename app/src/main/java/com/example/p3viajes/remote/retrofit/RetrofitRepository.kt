package com.example.p3viajes.remote.retrofit


import com.example.p3viajes.remote.api.JSONPlaceHolderApi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitRepository {
    private const val BaseURL = "https://apipractico3.jmacboy.com/"

    val okHttpClient = OkHttpClient.Builder().addInterceptor { chain ->
        val request = chain.request()
            .newBuilder()
            .addHeader("Authorization", "Bearer xyz")
            .build()
        chain.proceed(request)
    }.build()


    val api : JSONPlaceHolderApi by lazy {
        Retrofit.Builder()
            .baseUrl(BaseURL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(JSONPlaceHolderApi::class.java)
    }
}

/*@Database(entities = [Ingrediente::class,Receta::class, RecetaIngrediente::class],
    version = 1)
abstract class AppDatabase : RoomDatabase(){
    abstract fun recetaDao(): RecetaDao
    abstract fun ingredienteDao(): IngredienteDao
    abstract fun recetaIngredientesCrossRefDao(): RecetaIngredienteDao

    companion object {
        const val DB_NAME = "prueba-db"
        private var INSTANCE: AppDatabase? = null
        fun getInstance(context: Context): AppDatabase {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                    context,
                    AppDatabase::class.java, DB_NAME
                )
                    .allowMainThreadQueries()
                    .build()
            }
            return INSTANCE!!
        }
    }
}*/