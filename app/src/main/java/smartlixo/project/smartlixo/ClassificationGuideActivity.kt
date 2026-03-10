package smartlixo.project.smartlixo

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import smartlixo.project.smartlixo.databinding.ActivityClassificationGuideBinding

class ClassificationGuideActivity : AppCompatActivity() {

    private lateinit var binding: ActivityClassificationGuideBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityClassificationGuideBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.botaoVoltar.setOnClickListener {
            startActivity(Intent(this,MainActivity::class.java))
            finish()
        }

        binding.cardViewVidro.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","vidro")
            startActivity(intent)
        }

        binding.cardViewPlastico.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","plastico")
            startActivity(intent)
        }

        binding.cardViewPapel.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","papel")
            startActivity(intent)
        }

        binding.cardViewMetal.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","metal")
            startActivity(intent)
        }

        binding.cardViewOrganico.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","organico")
            startActivity(intent)
        }

        binding.cardViewNaoReciclavel.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","naoReciclavel")
            startActivity(intent)
        }

        binding.cardViewMadeira.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","madeira")
            startActivity(intent)
        }

        binding.cardViewPerigoso.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","perigoso")
            startActivity(intent)
        }

        binding.cardViewHospitalar.setOnClickListener {
            val intent =Intent(this, ClassificationMateriaisActivity::class.java)
            intent.putExtra("tipo","hospitalar")
            startActivity(intent)
        }


    }
}