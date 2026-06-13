package com.example.appmel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appmel.ui.theme.AppMelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppMelTheme {
                TelaInicial()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaInicial() {
    // Estado único compartilhado pelos dois TextFields (valores duplicados/espelhados)
    var textoDigitado by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("História da Computação") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            // Requisito: Elementos posicionados no MEIO vertical da tela
            verticalArrangement = Arrangement.Center
        ) {

            // Sub-container para organizar a lista de nomes
            Column(
                modifier = Modifier.fillMaxWidth(),
                // Requisito: Nomes ALINHADOS À DIREITA da tela
                horizontalAlignment = Alignment.End
            ) {
                Text(text = "Alan Turing", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Ada Lovelace", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Grace Hopper", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Margaret Hamilton", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Steve Wozniak", style = MaterialTheme.typography.bodyLarge)
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Requisito: Um TextField padrão
            TextField(
                value = textoDigitado,
                onValueChange = { textoDigitado = it }, // Atualiza o estado único
                label = { Text("TextField Padrão") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Requisito: Um OutlineTextField
            OutlinedTextField(
                value = textoDigitado, // Usa o mesmo estado do TextField de cima
                onValueChange = { textoDigitado = it }, // Atualiza o mesmo estado único
                label = { Text("OutlinedTextField") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
