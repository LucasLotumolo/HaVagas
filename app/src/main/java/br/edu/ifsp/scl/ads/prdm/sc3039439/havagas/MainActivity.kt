package br.edu.ifsp.scl.ads.prdm.sc3039439.havagas

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsCompat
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
    }
}