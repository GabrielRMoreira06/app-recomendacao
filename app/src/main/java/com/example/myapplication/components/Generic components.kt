package com.example.myapplication.components
import android.graphics.Paint
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.accentColor
import com.example.myapplication.ui.theme.disabledGray
import androidx.compose.runtime.setValue
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.example.myapplication.ui.theme.darkGray
import com.example.myapplication.ui.theme.errorRedColor
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material3.IconButton
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import com.example.myapplication.R
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
@Composable
    fun ColorButton(active: Boolean, text: String, icon: ImageVector, onClick: () -> Unit, fontsize: Int=16 ){

        Button(onClick = onClick,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (active) accentColor else disabledGray,
                    contentColor = Color.White
                ),
            modifier = Modifier.width(308.dp).height(56.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = "Ícone de Login",
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                fontSize = fontsize.sp,
                fontWeight = FontWeight.Medium

            )
        }
    }

    @Composable
    fun OutlineButton( text: String, Icon: ImageVector, Onclick: () -> Unit, fontsize: Int = 16, iconsize: Int=16){

        Button(onClick = Onclick,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.White

            ),
            border = BorderStroke(
                width = 2.dp,
                color = accentColor
            ),
            modifier = Modifier.width(308.dp).height(56.dp).padding(0.dp)
        ) {
            Icon(
                imageVector = Icon,
                contentDescription = "Ícone de Login",
                modifier = Modifier.height(iconsize.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                fontSize = fontsize.sp,
                fontWeight = FontWeight.Medium

            )
        }
    }

@Composable
fun TextField(label: String, placeholder: String, value: String, onValueChange: (String) -> Unit, isPassword: Boolean) {

    TextField(
        value = value,
        onValueChange = onValueChange ,


        modifier = Modifier
            .width(307.dp)
            .height(56.dp),

        label = { Text(label) },
        placeholder = { Text(placeholder) },
        singleLine = true,


        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (isPassword) KeyboardType.Password else KeyboardType.Text
        ),

        colors = TextFieldDefaults.colors(

            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color(0xFF3AC4CA),
            unfocusedIndicatorColor = Color.Gray,
            disabledIndicatorColor = Color.Gray,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            disabledTextColor = Color.White,
            focusedLabelColor = Color(0xFF3AC4CA),
            unfocusedLabelColor = Color.Gray,
            disabledLabelColor = Color.Gray,
            focusedPlaceholderColor = Color.Gray,
            unfocusedPlaceholderColor = Color.Gray,
            disabledPlaceholderColor = Color.Gray
        ),

    )
}


// ... outros imports

@Composable
fun SearchBar(
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    onResetQuery: () -> Unit,
) {
    OutlinedTextField(
        value = searchQuery,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(50),
        placeholder = {
            Text(text = "Pesquisar uma obra")
        },

        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Ícone de busca",
                tint = accentColor
            )
        },

        trailingIcon = {
            if (searchQuery.isNotEmpty()) {
                IconButton(
                    onClick = {
                        onQueryChange("")
                        onResetQuery()
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Limpar busca",
                        tint = accentColor
                    )
                }
            }
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearch() }),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = accentColor,
            unfocusedBorderColor = accentColor,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            unfocusedPlaceholderColor = darkGray
        ),
        singleLine = true
    )
}

@Composable
fun ErrorChip(message: String){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.width(307.dp)
            .height(40.dp)
            .border(
            width = 1.dp,
            color = errorRedColor,
            shape = RoundedCornerShape(8.dp)
        )
    ){
        Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Icone Erro",
            tint = errorRedColor,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = message,
            color = Color.White,
            fontSize = 14.sp
        )
    }
}




@Composable
fun LoadingScreen(){
    val infiniteTransition = rememberInfiniteTransition(label = "infinite transition")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation animation"
    )

    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Icon(
            imageVector = Icons.Default.HourglassEmpty,
            tint = Color.White,
            contentDescription = "Iconne de ampulheta",
            modifier = Modifier.size(64.dp).rotate(angle)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Image(
            painter = painterResource(id = R.drawable.loadingcharacter),
            contentDescription = "personagem tela de carregamento",
            modifier = Modifier.height(300.dp)

        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "CARREGANDO...", fontSize = 24.sp, textAlign = TextAlign.Center, color = Color.White)
    }

}