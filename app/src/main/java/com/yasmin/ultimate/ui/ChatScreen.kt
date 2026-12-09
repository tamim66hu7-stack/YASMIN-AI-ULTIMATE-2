package com.yasmin.ultimate.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.yasmin.ultimate.ai.GeminiService
import kotlinx.coroutines.launch

@Composable
fun ChatScreen() {
    val service = remember { GeminiService() }
    val messages = remember {
        mutableStateListOf<Pair<String, String>>()
    }
    var input by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF100B24))
            .imePadding()
            .padding(16.dp)
    ) {
        Text(
            "YASMIN AI",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFFE5A4FF)
        )

        Text("তোমার AI Assistant", color = Color.LightGray)

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            reverseLayout = true,
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            items(messages.reversed()) { message ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    horizontalAlignment = if (message.first == "You")
                        Alignment.End else Alignment.Start
                ) {
                    Surface(
                        color = if (message.first == "You")
                            Color(0xFF673AB7)
                        else Color(0xFF30234A),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            message.second,
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        if (loading) {
            Text(
                "ইয়াসমিন উত্তর দিচ্ছে...",
                color = Color(0xFFE5A4FF)
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("কিছু লিখো...") },
                enabled = !loading,
                singleLine = true
            )

            Spacer(Modifier.width(8.dp))

            Button(
                enabled = input.isNotBlank() && !loading,
                onClick = {
                    val question = input.trim()
                    input = ""
                    messages.add("You" to question)
                    messages.add("Yasmin" to "")
                    val answerIndex = messages.lastIndex
                    loading = true

                    scope.launch {
                        val answer = service.askStream(question) { chunk ->
                            messages[answerIndex] =
                                "Yasmin" to (messages[answerIndex].second + chunk)
                        }

                        if (answer.startsWith("Gemini সংযোগে সমস্যা:")) {
                            messages[answerIndex] = "Yasmin" to answer
                        }

                        loading = false
                    }
                }
            ) {
                Text("পাঠাও")
            }
        }
    }
}
