package smartlixo.project.smartlixo

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import smartlixo.project.smartlixo.databinding.ActivityMainBinding
import smartlixo.project.smartlixo.fragments.CalendarFragment
import smartlixo.project.smartlixo.fragments.HomeMapsFragment
import smartlixo.project.smartlixo.fragments.ProfileFragment
import smartlixo.project.smartlixo.fragments.TruckRoutesMapsFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        replaceFragment(HomeMapsFragment())//abrir direto na Home
        binding.menu.menu.findItem(R.id.imageButtonHome).setChecked(true)

        binding.apply { //enxergar tudo q há dentro do binding
            menu.setOnItemSelectedListener {
                when(it.itemId){
                    R.id.imageButtonGuiaDeClassificacao -> startActivity(Intent(this@MainActivity, ClassificationGuideActivity::class.java))
                    R.id.imageButtonCalendario -> replaceFragment(CalendarFragment())
                    R.id.imageButtonHome ->replaceFragment(HomeMapsFragment())
                    R.id.imageButtonRotasCaminhao ->replaceFragment(TruckRoutesMapsFragment())
                    R.id.imageButtonPerfil -> replaceFragment(ProfileFragment())
                }
                true
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.frameLayout, fragment)
        fragmentTransaction.commit()
    }
}