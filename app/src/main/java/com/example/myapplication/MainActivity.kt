package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.navigation.NavController
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.accentColor
import com.example.myapplication.ui.theme.backgroundColor
import java.nio.file.Files.size

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Box(modifier = Modifier.fillMaxSize().background(backgroundColor)) {
                    GlowBackground(
                        modifier = Modifier
                            .offset(y = (-100).dp, x = (-100).dp)
                    )
                    GlowBackground(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(y = 100.dp, x = 100.dp)
                    )

                    NavController()
                }
            }
        }
    }
}


@Composable
fun GlowBackground(modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(300.dp)
            .blur(
                radius = 100.dp,
                edgeTreatment = BlurredEdgeTreatment.Unbounded
            )
            .background(
                color = accentColor.copy(alpha = 0.25f),
                shape = CircleShape
            )
    )
}


