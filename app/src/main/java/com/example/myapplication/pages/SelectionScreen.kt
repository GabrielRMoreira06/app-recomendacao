package com.example.myapplication.pages

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.google.gson.annotations.SerializedName
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myapplication.api.AnimeData
import com.example.myapplication.ui.theme.disabledGray
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import com.example.myapplication.components.ColorButton
import com.example.myapplication.components.SearchBar
import com.example.myapplication.ui.theme.accentColor
import com.example.myapplication.ui.theme.darkGray
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import com.example.myapplication.components.LoadingScreen

@Composable
fun SelectionScreen(
    animeList: List<AnimeData>,
    selectedList: List<AnimeData>,
    onLoadData: () -> Unit,
    navigateRecommend: () -> Unit,
    updateSelectedList: (Boolean, AnimeData) -> Unit,
    searchanime: (String) -> Unit,
    resetSearch: () -> Unit,
) {
    LaunchedEffect(Unit) {

        if (animeList.isEmpty()) {
            onLoadData()
        }
    }

    val sortedList = remember(animeList) {
        animeList.sortedByDescending { selectedList.contains(it) }
    }

    Crossfade(targetState = animeList.size > 0, label = "transicao_carregamento") { hasAnimes ->
        if (hasAnimes) {
            Column(
                modifier = Modifier.fillMaxSize().padding(vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(color = Color.White)) {
                            append("ESCOLHA PELO MENOS ")
                        }
                        withStyle(style = SpanStyle(color = accentColor)) {
                            append("TRÊS OBRAS ")
                        }
                        withStyle(style = SpanStyle(color = Color.White)) {
                            append("PARA COMEÇAR.")
                        }
                    },
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    lineHeight = 30.sp
                )
                Spacer(modifier = Modifier.height(20.dp))

                var query by remember { mutableStateOf("") }
                SearchBar(
                    query,
                    onQueryChange = { query = it },
                    onSearch = { searchanime(query) },
                    onResetQuery = {
                        query = ""
                        resetSearch()
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 120.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    itemsIndexed(
                        items = sortedList,
                        key = { _, anime -> anime.id }
                    ) { index, anime ->

                        val isSelected = selectedList.contains(anime)


                        AnimeCardItem(
                            anime = anime,
                            isSelected = isSelected,
                            onClick = { updateSelectedList(isSelected, anime) }
                        )


                        LaunchedEffect(index) {
                            if (index >= animeList.size - 1) {
                                onLoadData()
                            }
                        }
                    }
                }
            }
            Box(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Column(){

                    ColorButton(
                        active = selectedList.size >= 3,
                        text = "Continuar",
                        icon = Icons.Default.ArrowForward,
                        onClick = { if (selectedList.size >= 3) navigateRecommend() }
                    )

                    Spacer(modifier = Modifier.height(16.dp))


                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (i in 0 until 5) {
                            if (i < selectedList.size) {
                                val anime = selectedList[i] 


                                Box(
                                    modifier = Modifier
                                        .height(64.dp)
                                        .width(44.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .border(2.dp, accentColor, RoundedCornerShape(6.dp))
                                ) {

                                    AsyncImage(
                                        model = anime.images.webp.smallImageUrl,
                                        contentDescription = "banner de ${anime.title}",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                            .clickable { updateSelectedList(true, anime) }
                                    )
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(2.dp)
                                            .size(20.dp)
                                            .clip(CircleShape)
                                            .background(darkGray.copy(alpha = 0.8f))
                                            .clickable { updateSelectedList(true, anime) },
                                        contentAlignment = Alignment.Center

                                    ) {
                                        Icon(

                                            imageVector = Icons.Default.Remove,
                                            contentDescription = "remove icon",
                                            modifier = Modifier.size(12.dp),
                                            tint = Color.White
                                        )
                                    }
                                }
                            } else {
                                Box(
                                    modifier = Modifier
                                        .height(64.dp)
                                        .width(44.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(darkGray)
                                        .border(1.dp, accentColor.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
                                )
                            }
                        }
                    }
                }
            }
        } else {
            LoadingScreen()
        }
    }
}

@Composable
fun AnimeCardItem(
    anime: AnimeData,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .border(
                width = 2.dp,
                color = if (isSelected) accentColor else darkGray,
                shape = RoundedCornerShape(8.dp)
            )
            .height(300.dp)
            .width(140.dp)
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AsyncImage(
            model = anime.images.webp.largeImageUrl,
            contentDescription = "capa de ${anime.title}",
            modifier = Modifier.weight(5f)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = anime.title,
            fontSize = 12.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )
    }
}