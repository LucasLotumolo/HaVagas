package br.edu.ifsp.scl.ads.prdm.sc3039439.havagas

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import android.widget.AdapterView
import androidx.appcompat.app.AlertDialog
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

        activityMainBinding.salvarBt.setOnClickListener {
            val sb = StringBuilder()

            sb.append("Nome: ${activityMainBinding.nomeCompletoEt.text}\n")
            sb.append("E-mail: ${activityMainBinding.emailEt.text}\n")
            sb.append("Receber atualizações: ${if (activityMainBinding.atualizacoesCb.isChecked) "Sim" else "Não"}\n")

            sb.append("Telefone: ${activityMainBinding.telefoneEt.text}\n")
            val telTipo = if (activityMainBinding.residencialRb.isChecked) {
                "Residencial"
            } else {
                "Comercial"
            }
            sb.append("Tipo telefone: $telTipo\n")

            if (activityMainBinding.telefoneCelularCb.isChecked) {
                sb.append("Celular: ${activityMainBinding.telefoneCelularEt.text}\n")
            }

            val sexo = if (activityMainBinding.masculinoRb.isChecked) "Masculino" else "Feminino"
            sb.append("Sexo: $sexo\n")

            sb.append("Data nascimento: ${activityMainBinding.dataNascimentoEt.text}\n")

            val formacao = activityMainBinding.formacaoSp.selectedItem.toString()
            sb.append("Formação: $formacao\n")

            when (activityMainBinding.formacaoSp.selectedItemPosition) {
                0, 1 -> sb.append("Ano formatura: ${activityMainBinding.anoFormaturaEt.text}\n")
                2, 3 -> {
                    sb.append("Ano conclusão: ${activityMainBinding.anoConclusaoEt.text}\n")
                    sb.append("Instituição: ${activityMainBinding.instituicaoEt.text}\n")
                }

                4, 5 -> {
                    sb.append("Ano conclusão: ${activityMainBinding.anoConclusao2Et.text}\n")
                    sb.append("Instituição: ${activityMainBinding.instituicao2Et.text}\n")
                    sb.append("Título monografia: ${activityMainBinding.tituloMonografiaEt.text}\n")
                    sb.append("Orientador: ${activityMainBinding.orientadorEt.text}\n")
                }
            }

            sb.append("Vagas de interesse: ${activityMainBinding.descricaoEt.text}\n")

            AlertDialog.Builder(this)
                .setTitle("Dados cadastrados")
                .setMessage(sb.toString())
                .setPositiveButton("OK", null)
                .show()
        }

        activityMainBinding.limparBt.setOnClickListener {
            activityMainBinding.nomeCompletoEt.text.clear()
            activityMainBinding.emailEt.text.clear()
            activityMainBinding.atualizacoesCb.isChecked = false
            activityMainBinding.telefoneEt.text.clear()
            activityMainBinding.residencialRb.isChecked = true
            activityMainBinding.telefoneCelularCb.isChecked = false
            activityMainBinding.telefoneCelularEt.text.clear()
            activityMainBinding.telefoneCelularEt.visibility = View.GONE
            activityMainBinding.masculinoRb.isChecked = true
            activityMainBinding.dataNascimentoEt.text.clear()
            activityMainBinding.formacaoSp.setSelection(0)
            activityMainBinding.anoFormaturaEt.text.clear()
            activityMainBinding.anoConclusaoEt.text.clear()
            activityMainBinding.instituicaoEt.text.clear()
            activityMainBinding.anoConclusao2Et.text.clear()
            activityMainBinding.instituicao2Et.text.clear()
            activityMainBinding.tituloMonografiaEt.text.clear()
            activityMainBinding.orientadorEt.text.clear()
            activityMainBinding.descricaoEt.text.clear()

            activityMainBinding.opcoesFundamentalMedioLl.visibility = View.GONE
            activityMainBinding.opcoesGraduacaoEspecializacaoLl.visibility = View.GONE
            activityMainBinding.opcoesMestradoDoutoradoLl.visibility = View.GONE
        }
    }
}