package com.eva.companion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign

private val Purple = Color(0xFFB58AE8)
private val DeepPurple = Color(0xFF7650A8)
private val Panel = Color(0x332A2038)
private val TextWhite = Color(0xFFF4F0FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EvaApp() }
    }
}

private data class ChatMessage(val text: String, val fromEva: Boolean)

@Composable
private fun EvaApp() {
    var draft by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Ну здравствуй. Я Ева. Надеюсь, ты сегодня не задумал ничего слишком гениального.", true),
            ChatMessage("Привет, Ева! Рад знакомству.", false),
            ChatMessage("Посмотрим, насколько ты интересный собеседник, упрямец.", true)
        )
    }
    val wide = LocalConfiguration.current.screenWidthDp >= 700

    MaterialTheme(colorScheme = darkColorScheme()) {
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.linearGradient(listOf(Color(0xFF09080D), Color(0xFF171020), Color(0xFF08070B)))
            ).padding(12.dp)
        ) {
            if (wide) {
                Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    EvaCharacterPanel(Modifier.weight(0.43f).fillMaxHeight())
                    ChatPanel(
                        modifier = Modifier.weight(0.57f).fillMaxHeight(),
                        messages = messages,
                        draft = draft,
                        onDraftChange = { draft = it },
                        onSend = {
                            val value = draft.trim()
                            if (value.isNotEmpty()) {
                                messages.add(ChatMessage(value, false))
                                draft = ""
                            }
                        }
                    )
                }
            } else {
                Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    EvaCharacterPanel(Modifier.weight(0.38f).fillMaxWidth())
                    ChatPanel(
                        modifier = Modifier.weight(0.62f).fillMaxWidth(),
                        messages = messages,
                        draft = draft,
                        onDraftChange = { draft = it },
                        onSend = {
                            val value = draft.trim()
                            if (value.isNotEmpty()) {
                                messages.add(ChatMessage(value, false))
                                draft = ""
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun EvaCharacterPanel(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .border(1.dp, Purple.copy(alpha = 0.55f), RoundedCornerShape(20.dp))
            .background(Panel, RoundedCornerShape(20.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("ЕВА", color = TextWhite, fontSize = 24.sp, fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
            Text("Твоя виртуальная спутница", color = Purple, fontSize = 12.sp)
        }
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(vertical = 12.dp)
                .background(Color(0x33201829), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Е", color = Purple, fontSize = 76.sp, fontWeight = FontWeight.Light)
                Text("Место для 3D-персонажа", color = TextWhite.copy(alpha = 0.75f), fontSize = 13.sp)
                Text("Чёрная футболка • синие джинсы", color = Purple, fontSize = 11.sp, textAlign = TextAlign.Center)
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            InfoChip("Настроение", "С характером")
            InfoChip("Отношения", "Знакомство")
        }
        Spacer(Modifier.height(10.dp))
        Text("Галерея   ·   Гардероб   ·   Календарь", color = TextWhite.copy(alpha = 0.65f), fontSize = 11.sp)
    }
}

@Composable
private fun InfoChip(title: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Purple, fontSize = 10.sp)
        Text(value, color = TextWhite, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun ChatPanel(
    modifier: Modifier,
    messages: List<ChatMessage>,
    draft: String,
    onDraftChange: (String) -> Unit,
    onSend: () -> Unit
) {
    Column(
        modifier = modifier
            .border(1.dp, Purple.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
            .background(Color(0x221A1422), RoundedCornerShape(20.dp))
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Ева", color = TextWhite, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text("На связи", color = Color(0xFF9BCB9A), fontSize = 11.sp)
            }
            Text("♥  ♡", color = Purple, fontSize = 18.sp)
        }
        HorizontalDivider(color = Purple.copy(alpha = 0.25f), modifier = Modifier.padding(vertical = 8.dp))
        LazyColumn(Modifier.weight(1f).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            items(messages) { message ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = if (message.fromEva) Arrangement.Start else Arrangement.End) {
                    Text(
                        text = message.text,
                        color = TextWhite,
                        fontSize = 14.sp,
                        modifier = Modifier.widthIn(max = 340.dp)
                            .border(1.dp, Purple.copy(alpha = if (message.fromEva) 0.8f else 0.45f), RoundedCornerShape(14.dp))
                            .background(if (message.fromEva) DeepPurple.copy(alpha = 0.38f) else Color.Transparent, RoundedCornerShape(14.dp))
                            .padding(horizontal = 12.dp, vertical = 9.dp)
                    )
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("Эмоции", "Наряд", "Подарок").forEach { label ->
                Text(label, color = Purple, fontSize = 10.sp, modifier = Modifier.weight(1f).border(1.dp, Purple.copy(alpha = 0.35f), RoundedCornerShape(10.dp)).padding(7.dp), textAlign = TextAlign.Center)
            }
        }
        Row(
            Modifier.fillMaxWidth().padding(top = 9.dp)
                .border(1.dp, Purple.copy(alpha = 0.65f), RoundedCornerShape(14.dp)).padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicTextField(
                value = draft,
                onValueChange = onDraftChange,
                modifier = Modifier.weight(1f),
                textStyle = androidx.compose.ui.text.TextStyle(color = TextWhite, fontSize = 14.sp),
                decorationBox = { inner ->
                    Box {
                        if (draft.isEmpty()) Text("Напиши Еве сообщение…", color = TextWhite.copy(alpha = 0.45f), fontSize = 14.sp)
                        inner()
                    }
                }
            )
            Spacer(Modifier.width(8.dp))
            TextButton(onClick = onSend) { Text("Отправить", color = Purple) }
        }
    }
}
