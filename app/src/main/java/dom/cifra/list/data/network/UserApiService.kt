package dom.cifra.list.data.network

import dom.cifra.list.data.model.ImagesResponse
import dom.cifra.list.data.model.User
import retrofit2.http.GET
import retrofit2.http.Path

interface UserApiService {

    @GET("users")
    suspend fun getUsers(): List<User>

    @GET("https://dog.ceo/api/breeds/image/random/{count}")
    suspend fun getUserImages(@Path("count") count: Int = 10): ImagesResponse

}
