package smartlixo.project.smartlixo.data

import com.google.android.gms.maps.model.LatLng
import retrofit2.http.GET
import retrofit2.http.Query
import smartlixo.project.smartlixo.data.model.DirectionsClass

interface ApiInterface {
    @GET("json?")
    fun getCurrentRoute(
        @Query ("destination") destination: String,
        @Query ("origin") origin: String,
        @Query ("key") apiKey: String,
        @Query ("units") units: String
    ): retrofit2.Call<DirectionsClass>
}
