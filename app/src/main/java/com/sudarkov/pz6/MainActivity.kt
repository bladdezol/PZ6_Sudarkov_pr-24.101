package com.sudarkov.pz6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sudarkov.pz6.ui.theme.SportTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var dark by rememberSaveable { mutableStateOf(false) }
            SportTheme(darkTheme = dark) { StateLearningScreen(dark, { dark = !dark }) }
        }
    }
}

@Composable
fun StateLearningScreen(dark: Boolean, onToggleTheme: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("Влад") }
    var note by rememberSaveable { mutableStateOf("Сегодня выполняю практику Jetpack Compose") }
    var completed by rememberSaveable { mutableStateOf(false) }
    var counter by rememberSaveable { mutableIntStateOf(0) }
    var expanded by rememberSaveable { mutableStateOf(false) }
    val messages = listOf(
        "Compose строит интерфейс из composable-функций.",
        "remember сохраняет состояние во время рекомпозиции.",
        "mutableStateOf уведомляет Compose об изменениях значения."
    )
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Практика Jetpack Compose", style = MaterialTheme.typography.headlineMedium)
                Text("Уроки 6–10 • State и remember", style = MaterialTheme.typography.bodySmall)
            }
            TextButton(onClick = onToggleTheme) { Text(if (dark) "Светлая" else "Тёмная") }
        }
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
            item {
                Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("1. TextField и состояние", style = MaterialTheme.typography.titleLarge)
                        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Имя") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                        OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Заметка") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
                        Text("Привет, $name!", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            item {
                Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("2. Checkbox", style = MaterialTheme.typography.titleLarge)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = completed, onCheckedChange = { completed = it })
                            Text(if (completed) "Задание отмечено выполненным" else "Отметить задание выполненным")
                        }
                    }
                }
            }
            item {
                Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("3. Recomposition", style = MaterialTheme.typography.titleLarge)
                        Text("Кнопка меняет state, Compose автоматически обновляет текст.")
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Button(onClick = { counter++ }) { Text("Нажми меня") }
                            Spacer(Modifier.width(14.dp))
                            Text("Нажатий: $counter", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            item {
                Card(Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded }, shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("4. remember + mutableStateOf", style = MaterialTheme.typography.titleLarge)
                        Text(if (expanded) "Нажми, чтобы свернуть пояснение" else "Нажми, чтобы развернуть пояснение")
                        if (expanded) {
                            Spacer(Modifier.height(8.dp))
                            Text("remember хранит значение между рекомпозициями. mutableStateOf создаёт наблюдаемое состояние. При изменении значения все использующие его composable-функции перерисовываются.")
                        }
                    }
                }
            }
            item {
                Text("5. Список сообщений", style = MaterialTheme.typography.titleLarge)
                messages.forEachIndexed { index, message ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(14.dp)) {
                        Text("${index + 1}. $message", Modifier.padding(14.dp))
                    }
                }
            }
        }
    }
}
