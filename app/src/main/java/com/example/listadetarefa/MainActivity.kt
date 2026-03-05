package com.example.listadetarefa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.listadetarefa.ui.theme.ListaDeTarefaTheme

// 1. DATA CLASS (Ajustada)
data class Lista(
    val Nome: String,
    val Descricao: String,
    var Finalizado: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ListaDeTarefaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ListaScreen()
                }
            }
        }
    }
}

@Composable
fun ItemTarefaCard(lista: Lista) {
    var estaFinalizado by remember { mutableStateOf(lista.Finalizado) }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (estaFinalizado) Color(0xFFC8E6C9) else Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = estaFinalizado,
                onCheckedChange = { novoValor ->
                    estaFinalizado = novoValor
                    lista.Finalizado = novoValor
                },
                colors = CheckboxDefaults.colors(checkedColor = Color(0xFF2E7D32))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = lista.Nome,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    style = if (estaFinalizado)
                        LocalTextStyle.current.copy(textDecoration = TextDecoration.LineThrough)
                    else LocalTextStyle.current
                )
                Text(
                    text = lista.Descricao,
                    fontSize = 14.sp,
                    color = if (estaFinalizado) Color.DarkGray else Color.Gray
                )
            }
        }
    }
}

@Composable
fun ListaScreen() {
    val tarefas = remember { mutableStateListOf<Lista>() }

    var nomeTarefa by remember { mutableStateOf("") }
    var descricaoTarefa by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "To do List",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = nomeTarefa,
            onValueChange = { nomeTarefa = it },
            label = { Text("Nome da tarefa") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = descricaoTarefa,
            onValueChange = { descricaoTarefa = it },
            label = { Text("Descrição da tarefa") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (nomeTarefa.isNotEmpty()) {
                    tarefas.add(Lista(nomeTarefa, descricaoTarefa, false))
                    nomeTarefa = ""
                    descricaoTarefa = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Adicionar Tarefa")
        }
        Button(onClick = { tarefas.removeAll{it.Finalizado}
         },
            colors = ButtonDefaults.buttonColors(contentColor = Color.Red)
        ) {
            Text(text = "Remover Tarefa")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tarefas) { tarefa ->
                ItemTarefaCard(tarefa)
            }
        }
    }
}
