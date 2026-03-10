package smartlixo.project.smartlixo

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.Marker
import smartlixo.project.smartlixo.fragments.dataClasses.Place

class MarkerInfoAdapter(private val context: Context): GoogleMap.InfoWindowAdapter{
    override fun getInfoContents(marker: Marker): View? {
        return null
    }

    override fun getInfoWindow(marker: Marker): View? {
        val view = LayoutInflater.from(context).inflate(R.layout.custom_marker_info,null)
        val place = marker.tag as? Place ?: return null
        view.findViewById<TextView>(R.id.textViewTitle).text = place.name
        view.findViewById<ImageView>(R.id.imageViewMarker).setImageResource(place.image)
        view.findViewById<TextView>(R.id.textViewAddress).text = place.address
        view.findViewById<TextView>(R.id.textViewLatLng).text = place.latLng.toString()
        return view
    }

}