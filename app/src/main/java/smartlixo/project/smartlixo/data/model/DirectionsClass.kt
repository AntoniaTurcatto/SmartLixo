package smartlixo.project.smartlixo.data.model

data class DirectionsClass(
    val geocoded_waypoints: List<GeocodedWaypoint>,
    val routes: List<Route>,
    val status: String
)