package smartlixo.project.smartlixo.fragments.dataClasses

import com.google.android.gms.maps.model.LatLng

data class Place(
    val id: Int,
    val name: String,
    val latLng: LatLng,
    val address: String,
    val image: Int
)
