package com.example.myapplication.pages


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.components.TextField
import com.example.myapplication.R
import com.example.myapplication.components.ColorButton
import com.example.myapplication.ui.theme.accentColor
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.myapplication.components.ErrorChip

@Composable
fun RegisterScreen(onNavigateBack: () -> Unit, onCheckName: (String, String, String) -> Unit, onSubmit: (String, String) -> Unit, errorMessage: String)     {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }


    Column(modifier = Modifier.fillMaxSize().imePadding()
        .verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally,) {
        Image(
            painter = painterResource(id = R.drawable.registercharacter),
            contentDescription = "Registration Logo",
            modifier = Modifier.height(300.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(color = Color.White)) {
                    append("ESCREVA SUAS INFORMAÇÕES DE ")
                }
                withStyle(style = SpanStyle(color = accentColor)) {
                    append("CADASTRO")
                }
            },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 30.sp
        )
        Spacer(modifier = Modifier.height(24.dp))
        TextField("Username", "Myname Example", username, {username = it}, false)
        Spacer(modifier = Modifier.height(8.dp))
        TextField("Password", "Mypassword@123", password, {password = it}, true)
        Spacer(modifier = Modifier.height(8.dp))
        TextField("Confirm Password", "Mypassword@123", confirmPassword, {confirmPassword = it}, true)
        Spacer(modifier = Modifier.height(16.dp))
        if (errorMessage.isNotEmpty()) {
            ErrorChip(message = errorMessage)
        }
        Spacer(modifier = Modifier.height(16.dp))
        ColorButton(true, "CADASTRAR", Icons.Default.PersonAdd, { onCheckName(username, password, confirmPassword) })
    }


}

