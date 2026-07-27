package com.example.myapplication.pages


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.myapplication.R
import com.example.myapplication.api.AnimeAttribute
import com.example.myapplication.api.AnimeData
import com.example.myapplication.api.ImagesWrapper
import com.example.myapplication.api.WebpWrapper
import com.example.myapplication.ui.theme.accentColor
import com.example.myapplication.ui.theme.darkGray
import kotlin.coroutines.coroutineContext
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import com.example.myapplication.components.OutlineButton
import com.example.myapplication.ui.theme.backgroundColor
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material.icons.filled.LibraryAdd
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.TextStyle
import com.example.myapplication.components.ColorButton
import com.example.myapplication.components.LoadingScreen
import com.example.myapplication.ui.theme.disabledGray

@Composable
fun RecommendationScreen(onLoadRecommendation: (List<AnimeData>) -> Unit, //recebendo a função da viewmodel com parametro que tem que enviar
                         candidatesList: List<AnimeData>,
                         navigateSelection: () -> Unit,
                         selectedList: List<AnimeData>,
){
    val context = LocalContext.current

    LaunchedEffect(selectedList) {
        onLoadRecommendation(candidatesList)
    }

    Crossfade(targetState = candidatesList.size > 0, label = "transicao_carregamento") { hasAnimes ->
        if (hasAnimes) {
    Column( modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(color = accentColor)) {
                    append("TOP ")
                }
                withStyle(style = SpanStyle(color = Color.White)) {
                    append("RECOMENDAÇÕES")
                }
            },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 30.sp
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 400.dp),
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp),

            contentPadding = PaddingValues(bottom = 24.dp)
        ) {

            itemsIndexed(candidatesList.sortedByDescending { it.relevancePoints }) { index, anime ->
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, color = darkGray, shape = RoundedCornerShape(8.dp))
                    .height(300.dp)
                    .padding(16.dp)) {
                    Column(modifier = Modifier
                        .weight(2f)
                        .fillMaxHeight(), verticalArrangement = Arrangement.SpaceBetween) {
                        Text(
                        text = "#${index + 1} ${anime.title}",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                        Row(modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column( ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = "Score",
                                        tint = Color.White,
                                        modifier = Modifier.height(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = anime.score?.let { String.format(java.util.Locale.US, "%.1f", it) } ?: "N/A",
                                        color = Color.White,
                                        fontSize = 16.sp
                                    )
                                }
                                Text(text = "${anime.scored_by.toString()} Votos", color= disabledGray, fontSize = 12.sp)
                            }
                            Column() {
                                Text(text = "#${anime.rank}", color = Color.White, fontSize = 16.sp)
                                Text(text = "Popularidade", color=disabledGray, fontSize = 12.sp)
                            }

                        }
                        Text(text = anime.synopsis ?: "Sem sinopse disponível.",
                            maxLines = 5,
                            overflow = TextOverflow.Ellipsis,
                            color = Color.White
                            )

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            itemsIndexed(anime.genres) { _, genre ->
                                Text(
                                    text = genre.name,
                                    color = accentColor,
                                    fontSize = 12.sp,
                                    modifier = Modifier
                                        .border(1.dp, accentColor, RoundedCornerShape(4.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(), verticalArrangement  = Arrangement.SpaceBetween, horizontalAlignment = Alignment.CenterHorizontally  ) {
                        AsyncImage(
                            model = anime.images.webp.largeImageUrl,
                            contentDescription = "capa de ${anime.title}"
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlineButton(
                                text = "Trailer",
                                Icons.Default.ArrowOutward,
                                {
                                    anime.trailer?.url?.let { url ->
                                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                                        context.startActivity(intent)
                                    }
                                },
                            fontsize = 12,
                            iconsize = 12

                            )
                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Compatibilidade: ${anime.relevancePoints}%",
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            fontSize = 12.sp,
                            modifier = Modifier
                                .background(accentColor, shape = RoundedCornerShape(4.dp))
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        )

                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
            Box(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                contentAlignment = Alignment.BottomCenter
            ){
                ColorButton(active = true, text = "Nova Busca", icon = Icons.Default.LibraryAdd, navigateSelection)
            }
        } else {
            LoadingScreen()
        }
    }
}