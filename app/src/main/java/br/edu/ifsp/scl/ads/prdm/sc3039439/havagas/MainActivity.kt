package br.edu.ifsp.scl.ads.prdm.sc3039439.havagas

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsCompat
import android.widget.AdapterView
import br.edu.ifsp.scl.ads.prdm.sc3039439.havagas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val activityMainBinding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(activityMainBinding.root)

        activityMainBinding.telefoneCelularCb.setOnCheckedChangeListener { _, isChecked ->
            activityMainBinding.telefoneCelularEt.visibility =
                if (isChecked) {
                    View.VISIBLE
                } else {
                    View.GONE
                }
        }

        activityMainBinding.formacaoSp.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    activityMainBinding.opcoesFundamentalMedioLl.visibility = View.GONE
                    activityMainBinding.opcoesGraduacaoEspecializacaoLl.visibility = View.GONE
                    activityMainBinding.opcoesMestradoDoutoradoLl.visibility = View.GONE

                    when (position) {
                        0, 1 -> activityMainBinding.opcoesFundamentalMedioLl.visibility =
                            View.VISIBLE

                        2, 3 -> activityMainBinding.opcoesGraduacaoEspecializacaoLl.visibility =
                            View.VISIBLE

                        4, 5 -> activityMainBinding.opcoesMestradoDoutoradoLl.visibility =
                            View.VISIBLE
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }
    }
}