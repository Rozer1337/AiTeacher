package com.example.aiteacher.presentation.utill

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aiteacher.ui.theme.onsetFont

@Composable
fun TextEnter(
    modifier: Modifier = Modifier,
    onValueChange : (String) -> Unit,
    value : String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color(0xFFFFFDF8),
            unfocusedContainerColor = Color(0xFFFFFDF8),
            focusedBorderColor = Color(0xFFD9D2C3),
            unfocusedBorderColor = Color(0xFFD9D2C3),
            focusedTextColor = Color(0xFF1D1C1A),
            unfocusedTextColor = Color(0xFF1D1C1A),
            cursorColor = Color.Unspecified
        ),
        textStyle = LocalTextStyle.current.copy(
            fontSize = 16.sp,
            fontFamily = onsetFont
        )
    )
}