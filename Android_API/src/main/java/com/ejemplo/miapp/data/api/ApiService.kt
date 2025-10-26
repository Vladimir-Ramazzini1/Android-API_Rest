import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): Response<List<User>>
    
    // Puedes agregar más endpoints según necesites
    // @GET("users/{id}")
    // suspend fun getUserById(@Path("id") id: Int): Response<User>
}