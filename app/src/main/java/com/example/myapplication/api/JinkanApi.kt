package com.example.myapplication.api
import com.google.gson.annotations.SerializedName
import retrofit2.http.GET
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Path
import retrofit2.http.Query

interface JinkanApiService {
    @GET("top/anime")
    suspend fun getTopAnimes(
        @Query("page") page: Int
    ): JinkanResponse

    @GET("anime/{id}")
    suspend fun getAnimeById(@Path("id") id: Int): AnimeResponse

    @GET("anime")
    suspend fun getAnimesByGenres(
        @Query("genres") genres: String
    ): JinkanResponse

        @GET("anime")
        suspend fun searchAnime(
            @Query("q") query: String,
            @Query("page") page: Int = 1
        ): JinkanResponse
}

object RetrofitClient {
    private const val BASE_URL = "https://api.tenrai.org/v1/"

    val apiService: JinkanApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(JinkanApiService::class.java)
    }
}

data class JinkanResponse(
    val data: List<AnimeData>
)
data class AnimeResponse(
    val data: AnimeData
)
data class AnimeData(
    @SerializedName("mal_id") val id: Int,
    val title: String,
    val images: ImagesWrapper,
    val genres: List<AnimeAttribute>,
    val themes: List<AnimeAttribute>,
    val studios: List<AnimeAttribute>,
    val rank: Int?,
    val score: Double,
    val synopsis: String,
    val rating: String?,
    val scored_by: Int,
    var relevancePoints: Int = 0,
    val trailer: TrailerWrapper?

)

data class AnimeAttribute(
    @SerializedName("mal_id") val id: Int,
    val name: String
)
data class ImagesWrapper(
    val webp: WebpWrapper
)


data class WebpWrapper(
    @SerializedName("large_image_url") val largeImageUrl: String,
    @SerializedName("small_image_url") val smallImageUrl: String
)

data class TrailerWrapper(
    val url: String?,
)
