package com.example.myapplication.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.components.ColorButton
import com.example.myapplication.components.LoadingScreen
import com.example.myapplication.components.OutlineButton
import com.example.myapplication.ui.theme.accentColor

@Composable
fun WelcomeScreen( onNavigateRegister: ()-> Unit, onNavigateLogin: ()-> Unit){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.welcomecharacter),
            contentDescription = "Personagem central",
            modifier = Modifier.height(300.dp),

        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(color = accentColor)) {
                    append("WELCOME ")
                }
                withStyle(style = SpanStyle(color = Color.White)) {
                    append("TO MY APP")
                }
            },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(24.dp))
        ColorButton(true, "Entrar", Icons.AutoMirrored.Filled.Login, onNavigateLogin)
        Spacer(modifier = Modifier.height(16.dp))
        OutlineButton("Registrar", Icons.Default.PersonAdd, onNavigateRegister)
    }

}