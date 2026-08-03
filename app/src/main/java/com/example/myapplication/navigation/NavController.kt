package com.example.myapplication.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.pages.LoginScreen
import com.example.myapplication.pages.RecommendationScreen
import com.example.myapplication.pages.RegisterScreen
import com.example.myapplication.pages.SelectionScreen
import com.example.myapplication.pages.WelcomeScreen
import com.example.myapplication.ui.theme.disabledGray
import com.example.myapplication.viewmodel.AppViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun NavController(){


    val myappViewModel: AppViewModel = viewModel()

    val navController = rememberNavController()



    LaunchedEffect(Unit) {
        myappViewModel.navEvent.collectLatest { rota ->
            navController.navigate(rota){
                popUpTo(0) {
                    inclusive = true
                }
            }
        }
    }


    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically ,horizontalArrangement = Arrangement.Center){

                IconButton(
                    onClick = {
                            navController.popBackStack()
                    },

                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White,
                        modifier = Modifier.height(16.dp)
                    )
                }
                Spacer( modifier = Modifier.weight(1f))
                if(myappViewModel.loggedUser.isNotEmpty()){
                Text(
                    text = myappViewModel.loggedUser,
                    modifier = Modifier.padding(end = 4.dp),
                    color = disabledGray
                )
                IconButton(onClick = {
                    myappViewModel.onLogout()
                    navController.navigate("welcome") { popUpTo(0) }
                }) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Logout",
                            tint = disabledGray,
                            modifier = Modifier.height(16.dp)
                        )
                }
                }
        }

        }
    ) { innerPadding ->
    Box(modifier = Modifier.padding(innerPadding).fillMaxSize().padding(horizontal = 16.dp)) {
        NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(
                onNavigateRegister = { navController.navigate("register") },
                onNavigateLogin = {navController.navigate("login")}
            )
        }
        composable(route="login"){
            LoginScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogin = { username, password -> myappViewModel.onLoginUser(username, password) },
                errorMessage = myappViewModel.errorMessage
            )
        }
        composable(route="register"){
            RegisterScreen(onNavigateBack = {navController.popBackStack()},
                onCheckName = { user, pass, confirm ->
                    myappViewModel.onCheckName(user, pass, confirm)
                },
                onSubmit = { name, password ->
                    myappViewModel.onSubmitUser(name, password)
                },
                errorMessage = myappViewModel.errorMessage
                )
        }
        composable(route="selection"){
            SelectionScreen(onLoadData = {myappViewModel.loadanimes()},
                            animeList = myappViewModel.animeList,
                            selectedList = myappViewModel.selectedList,
                            navigateRecommend = { navController.navigate("recommendation")},
                            updateSelectedList = { isSelected, anime ->
                                myappViewModel.updateSelectedList(isSelected, anime)
                            },
                            resetSearch = {myappViewModel.resetsearch()},
                            searchanime = { query -> myappViewModel.searchAnime(query) }
            )

        }
        composable(route = "recommendation") {
            RecommendationScreen(
                onLoadRecommendation = { myappViewModel.searchRecommendations() },
                candidatesList = myappViewModel.candidatesList,
                navigateSelection = { myappViewModel.animeList = emptyList()
                    navController.navigate("selection")},
                selectedList = myappViewModel.selectedList
            )
        }

    }
    }
    }

}

