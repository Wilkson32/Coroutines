package com.example.coroutineapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {

    private val activityScope = CoroutineScope(Dispatchers.Main)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnCalculo = findViewById<Button>(R.id.btnCalculo)
        val btnBuscarDados = findViewById<Button>(R.id.btnBuscar)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnCalculo.setOnClickListener {
            txtResultado.text = "Calculando..."
            activityScope.launch {
                val resultado = simularCalculoDemorado()
                txtResultado.text = "Resultado do cálculo: $resultado"
            }
        }

        btnBuscarDados.setOnClickListener {
            txtResultado.text = "Buscando dados..."
            activityScope.launch {
                val dados = buscarDadosSimulado()
                txtResultado.text = "Dados recebidos: $dados"
            }
        }
    }

    private suspend fun simularCalculoDemorado(): Int {
        delay(3000)
        return (1..1000).random()
    }

    private suspend fun buscarDadosSimulado(): String = withContext(Dispatchers.IO) {
        delay(2000)
        return@withContext "Lista de usuários: Ana, João, Maria"
    }

    override fun onDestroy() {
        super.onDestroy()
        activityScope.cancel()
    }
}

/*
Explicação:

✅ O uso de coroutines permite executar tarefas demoradas (como cálculos ou requisições)
sem travar a interface do usuário (UI Thread).

- 'launch' é usado para iniciar uma coroutine no escopo da Activity.
- 'suspend' indica funções que podem ser pausadas e retomadas sem bloquear a thread.
- 'delay()' simula o tempo de processamento ou resposta da rede.

🔹 Benefício:
Com coroutines, o app continua responsivo enquanto as tarefas assíncronas são executadas.
Sem elas, seria necessário usar Threads e Handlers manualmente, o que aumenta a complexidade.
*/
