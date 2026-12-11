package com.example.aiteacher.presentation.chatscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight.Companion.W400
import androidx.compose.ui.text.font.FontWeight.Companion.W500
import androidx.compose.ui.text.font.FontWeight.Companion.W600
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aiteacher.R
import com.example.aiteacher.ui.theme.literataFont
import com.example.aiteacher.ui.theme.onsetFont
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ChatScreen(
    chatId : Int?,
    bookId : Int?
) {
    var selectedQuickAction by remember { mutableStateOf("Кратко") }

    val viewmodel = koinViewModel<ChatViewmodel>()
    val state = viewmodel.chatScreenState.collectAsState()

    val context = LocalContext.current

    Scaffold(
        containerColor = Color(0xFFF5F2EA),
        topBar = {
            Column {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFF5F2EA)
                    ),
                    navigationIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_left_small),
                            contentDescription = "Назад",
                            modifier = Modifier
                                .padding(start = 26.dp, end = 12.dp)
                                .size(22.dp),
                            tint = Color(0xFF1D1C1A)
                        )
                    },
                    title = {
                        Column(

                        ) {
                            Text(
                                text = "Повторение главы 2",
                                fontFamily = onsetFont,
                                fontWeight = W600,
                                fontSize = 17.sp,
                                color = Color(0xFF171614),
                            )
                            Text(
                                text = "Биология. 6 класс",
                                fontFamily = onsetFont,
                                fontWeight = W400,
                                fontSize = 13.sp,
                                color = Color(0xFF5E5A52)
                            )
                        }
                    },
                    actions = {
                        Icon(
                            painter = painterResource(R.drawable.ic_dots_vertical),
                            contentDescription = "Меню",
                            modifier = Modifier
                                .padding(end = 26.dp)
                                .size(20.dp),
                            tint = Color(0xFF1D1C1A)
                        )
                    }
                )
                HorizontalDivider(
                    thickness = 1.dp,
                    color = Color(0xFFE3DDD0)
                )
            }
        },
        bottomBar = {

        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 24.dp),
                contentPadding = PaddingValues(vertical = 20.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterEnd
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(
                                    RoundedCornerShape(
                                        topStart = 20.dp,
                                        topEnd = 20.dp,
                                        bottomStart = 20.dp,
                                        bottomEnd = 6.dp
                                    )
                                )
                                .background(Color(0xFF3544A8))
                                .padding(horizontal = 18.dp, vertical = 12.dp)
                        ) {
                            Text(
                                text = "Кратко: § 6",
                                fontFamily = onsetFont,
                                fontWeight = W500,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                }

                item {
                    ParagraphCard(
                        title = "§ 6. Ткани растений",
                        subtitle = "Стр. 26–29 · открыть в PDF",
                        onClick = {}
                    )
                    Spacer(Modifier.height(22.dp))
                }

                item {
                    Text(
                        text = "Краткое содержание",
                        fontFamily = literataFont,
                        fontWeight = W600,
                        fontSize = 22.sp,
                        color = Color(0xFF171614)
                    )
                    Spacer(Modifier.height(12.dp))
                }

                item {
                    Text(
                        text = "Ткань — группа клеток, похожих по строению и выполняющих одну работу. У растений есть пять основных тканей:",
                        fontFamily = onsetFont,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        color = Color(0xFF171614)
                    )
                    Spacer(Modifier.height(16.dp))
                }
            }

            ChatBottomBar(
                text = state.value.promptText,
                onTextChange =  viewmodel::onPromptTextFieldUpdated,
                selectedAction = selectedQuickAction,
                onActionClick = { selectedQuickAction = it },
                onSendClick = {
                    viewmodel.sendRequest(
                        userRequest = state.value.promptText,
                        context = context
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun ParagraphCard(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFFFFDF8))
            .border(1.dp, Color(0xFFE6E1D5), RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF3D86A)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "§",
                fontFamily = literataFont,
                fontWeight = W600,
                fontSize = 22.sp,
                color = Color(0xFF171614)
            )
        }

        Spacer(Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontFamily = onsetFont,
                fontWeight = W600,
                fontSize = 15.sp,
                color = Color(0xFF171614)
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontFamily = onsetFont,
                fontSize = 13.sp,
                color = Color(0xFF5E5A52)
            )
        }

        Icon(
            painter = painterResource(R.drawable.ic_arrow_left_small),
            contentDescription = null,
            tint = Color(0xFF5E5A52),
            modifier = Modifier.size(20.dp)
                .rotate(180F)
        )
    }
}

@Composable
private fun ChatBottomBar(
    text : String,
    onTextChange: (String) -> Unit,
    selectedAction: String,
    onActionClick: (String) -> Unit,
    onSendClick: () -> Unit,
    modifier : Modifier
) {
    val actions = listOf("План пересказа", "Вопросы", "Кратко")

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFFFFDF8))
    ) {
        HorizontalDivider(thickness = 1.dp, color = Color(0xFFE3DDD0))

        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(actions.size) { index ->
                    val action = actions[index]
                    val isSelected = action == selectedAction

                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(
                                if (isSelected) Color(0xFF3544A8) else Color(0xFFFFFDF8)
                            )
                            .border(
                                width = 1.dp,
                                color = if (isSelected) Color.Transparent else Color(0xFFDCD6C8),
                                shape = CircleShape
                            )
                            .clickable { onActionClick(action) }
                            .padding(horizontal = 18.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = action,
                            fontFamily = onsetFont,
                            fontWeight = W600,
                            fontSize = 14.sp,
                            color = if (isSelected) Color.White else Color(0xFF171614)
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFF3EFE6))
                        .border(1.dp, Color(0xFFE2DDD1), CircleShape)
                        .padding(horizontal = 18.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (text.isEmpty()) {
                        Text(
                            text = "Например: § 7",
                            fontFamily = onsetFont,
                            fontSize = 15.sp,
                            color = Color(0xFF8C867B)
                        )
                    }
                    BasicTextField(
                        value = text,
                        onValueChange = { onTextChange(it) },
                        singleLine = true,
                        textStyle = TextStyle(
                            fontFamily = onsetFont,
                            fontSize = 15.sp,
                            color = Color(0xFF171614)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(Modifier.width(10.dp))

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF3544A8))
                        .clickable { onSendClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_right),
                        contentDescription = "Отправить",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                            .rotate(270F)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatScreenPreview() {
    ChatScreen(null, null)
}