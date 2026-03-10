package smartlixo.project.smartlixo

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import smartlixo.project.smartlixo.databinding.ActivityClassificationMateriaisBinding

class ClassificationMateriaisActivity : AppCompatActivity() {

    private lateinit var binding: ActivityClassificationMateriaisBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityClassificationMateriaisBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val intentExtra = intent.getStringExtra("tipo")
        when(intentExtra){
            "vidro"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.vidro)
                binding.textView1.text=resources.getString(R.string.text1_vidro)
                binding.textView2.text=resources.getString(R.string.text2_vidro)
                binding.textView3.text=resources.getString(R.string.text3_vidro)
                binding.textView4.text=resources.getString(R.string.text4_vidro)
                binding.textView5.text=resources.getString(R.string.text5_vidro)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_vidro)
            }
            "plastico"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.plastico)
                binding.textView1.text=resources.getString(R.string.text1_plastico)
                binding.textView2.text=resources.getString(R.string.text2_plastico)
                binding.textView3.text=resources.getString(R.string.text3_plastico)
                binding.textView4.text=resources.getString(R.string.text4_plastico)
                binding.textView5.text=resources.getString(R.string.text5_plastico)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_plastico)
            }
            "papel"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.papel)
                binding.textView1.text=resources.getString(R.string.text1_papel)
                binding.textView2.text=resources.getString(R.string.text2_papel)
                binding.textView3.text=resources.getString(R.string.text3_papel)
                binding.textView4.text=resources.getString(R.string.text4_papel)
                binding.textView5.text=resources.getString(R.string.text5_papel)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_papel)
            }
            "metal"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.metal)
                binding.textView1.text=resources.getString(R.string.text1_metal)
                binding.textView2.text=resources.getString(R.string.text2_metal)
                binding.textView3.text=resources.getString(R.string.text3_metal)
                binding.textView4.text=resources.getString(R.string.text4_metal)
                binding.textView5.text=resources.getString(R.string.text5_metal)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_metal)
            }
            "organico"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.organico)
                binding.textView1.text=resources.getString(R.string.text1_organico)
                binding.textView2.text=resources.getString(R.string.text2_organico)
                binding.textView3.text=resources.getString(R.string.text3_organico)
                binding.textView4.text=resources.getString(R.string.text4_organico)
                binding.textView5.text=resources.getString(R.string.text5_organico)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_organico)
            }
            "naoReciclavel"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.nao_reciclavel)
                binding.textView1.text=resources.getString(R.string.text1_nao_reciclavel)
                binding.textView2.text=resources.getString(R.string.text2_nao_reciclavel)
                binding.textView3.text=resources.getString(R.string.text3_nao_reciclavel)
                binding.textView4.text=resources.getString(R.string.text4_nao_reciclavel)
                binding.textView5.text=resources.getString(R.string.text5_nao_reciclavel)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_nao_reciclavel)
            }
            "madeira"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.madeira)
                binding.textView1.text=resources.getString(R.string.text1_madeira)
                binding.textView2.text=resources.getString(R.string.text2_madeira)
                binding.textView3.text=resources.getString(R.string.text3_madeira)
                binding.textView4.text=resources.getString(R.string.text4_madeira)
                binding.textView5.text=resources.getString(R.string.text5_madeira)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_madeira)
            }
            "perigoso"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.perigoso)
                binding.textView1.text=resources.getString(R.string.text1_perigoso)
                binding.textView2.text=resources.getString(R.string.text2_perigoso)
                binding.textView3.text=resources.getString(R.string.text3_perigoso)
                binding.textView4.text=resources.getString(R.string.text4_perigoso)
                binding.textView5.text=resources.getString(R.string.text5_perigoso)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_perigoso)
            }
            "hospitalar"->{
                binding.textViewTituloMaterial.text=resources.getString(R.string.hospitalar)
                binding.textView1.text=resources.getString(R.string.text1_hospitalar)
                binding.textView2.text=resources.getString(R.string.text2_hospitalar)
                binding.textView3.text=resources.getString(R.string.text3_hospitalar)
                binding.textView4.text=resources.getString(R.string.text4_hospitalar)
                binding.textView5.text=resources.getString(R.string.text5_hospitalar)
                binding.textViewFonte.text=resources.getString(R.string.text_fonte_hospitalar)
            }
        }
        binding.botaoVoltar.setOnClickListener {
            startActivity(Intent(this,ClassificationGuideActivity::class.java))
            finish()
        }
    }
}