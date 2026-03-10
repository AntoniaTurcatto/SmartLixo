package smartlixo.project.smartlixo.fragments

import androidx.fragment.app.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.core.content.ContextCompat

import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import smartlixo.project.smartlixo.BitmapHelper
import smartlixo.project.smartlixo.MarkerInfoAdapter
import smartlixo.project.smartlixo.R
import smartlixo.project.smartlixo.databinding.FragmentHomeMapsBinding
import smartlixo.project.smartlixo.fragments.dataClasses.Place

class HomeMapsFragment : Fragment() {

    private val places = arrayListOf(
        Place(
            0,
            "IFSul VA",
            LatLng(-29.63678926101442, -52.17038861733318),
            "Av. das Indústrias, 1865 - Universitário, Venâncio Aires - RS, 95800-000", R.drawable.mini_ifsul
        ),
        Place(
            1,
            "Parque do\nChimarrao",
            LatLng(-29.641766727676927, -52.19855608276398),
            "Ac. Imperatriz Dona Leopoldina, 2294-2586 - Leopoldina, Venâncio Aires - RS, 95800-000", R.drawable.parque_do_chimarrao
        )
    )
    private var _binding:FragmentHomeMapsBinding? = null
    private val binding get() = _binding!!
    private lateinit var gMap: GoogleMap

    private val callback = OnMapReadyCallback { googleMap ->
        gMap=googleMap
        /**
         * Manipulates the map once available.
         * This callback is triggered when the map is ready to be used.
         * This is where we can add markers or lines, add listeners or move the camera.
         * In this case, we just add a marker near Sydney, Australia.
         * If Google Play services is not installed on the device, the user will be prompted to
         * install it inside the SupportMapFragment. This method will only be triggered once the
         * user has installed Google Play services and returned to the app.
         */
        googleMap.setInfoWindowAdapter(MarkerInfoAdapter(requireContext()))
        val venancioAires = LatLng(-29.60639, -52.19194)//29º 36' 23" S, 52º 11' 31" W
        googleMap.addMarker(
            MarkerOptions().position(venancioAires).title("Marcador em Venâncio Aires")
        )
        places.forEach { place ->
            val marker = googleMap.addMarker(
                MarkerOptions()
                    .title(place.name)
                    .snippet(place.address)//trecho de texto
                    .position(place.latLng)//posição
                    .icon(
                        BitmapHelper.vectorToBitmap(
                            requireContext(),
                            R.drawable.baseline_park_24,
                            ContextCompat.getColor(
                                requireContext(),
                                android.R.color.holo_green_dark
                            )
                        )
                    )
            )
            marker?.tag = place

        }
        googleMap.moveCamera(CameraUpdateFactory.newLatLng(venancioAires))
        googleMap.setOnMapLoadedCallback {
            val bounds = LatLngBounds.builder()
            places.forEach {
                bounds.include(it.latLng)
            }
            googleMap.moveCamera(CameraUpdateFactory.newLatLngBounds(bounds.build(), 100))
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeMapsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val mapFragment = childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment?
        mapFragment?.getMapAsync(callback)
        binding.apply {
            val popupMenu = PopupMenu(context, btnChangeMap)
            popupMenu.menuInflater.inflate(R.menu.menu_customize_map, popupMenu.menu)

            popupMenu.setOnMenuItemClickListener {menuItem ->
                changeMap(menuItem.itemId)
                true
            }

            btnChangeMap.setOnClickListener {
                popupMenu.show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun changeMap(itemId:Int){
        when (itemId){
            R.id.default_map-> gMap?.mapType=GoogleMap.MAP_TYPE_NORMAL
            R.id.hybrid-> gMap?.mapType=GoogleMap.MAP_TYPE_HYBRID
        }
    }
}