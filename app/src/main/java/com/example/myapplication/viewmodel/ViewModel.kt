package com.example.myapplication.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.DataApp
import com.example.myapplication.api.AnimeData
import com.example.myapplication.api.RetrofitClient
import com.example.myapplication.database.User
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application){


    //funções de API
    var animeList by mutableStateOf<List<AnimeData>>(emptyList())
    var selectedList by mutableStateOf<List<AnimeData>>(emptyList())
    var candidatesList by mutableStateOf<List<AnimeData>>(emptyList())
    private var querypage = 1
    private var loading = false


    fun loadanimes() {
        if (loading) return //Quando loading vira true o return faz o código sair da função Carregar Animes pra não chamar a função várias vezes ao mesmo tempo

        loading = true

        viewModelScope.launch {
            try {
                val resposta = RetrofitClient.apiService.getTopAnimes(querypage)
                animeList = animeList + resposta.data
                querypage++

            } catch (e: Exception) {
                println("Erro ao buscar animes: ${e.message}")
            } finally {
                loading = false
            }
        }
    }


    fun searchAnime(query: String) {
        if (query.isBlank()) return

        loading = true
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.searchAnime(query)
                animeList = response.data
                querypage = 1
            } catch (e: Exception) {
                println("Erro ao pesquisar animes: ${e.message}")
            } finally {
                loading = false
            }
        }
    }

    fun resetsearch(){
        if (loading) return

        loading = true

        viewModelScope.launch {
            try {
                val resposta = RetrofitClient.apiService.getTopAnimes(1)
                animeList = resposta.data
                querypage= 1

            } catch (e: Exception) {
                println("Erro ao buscar animes: ${e.message}")
            } finally {
                loading = false
            }
        }
    }
    fun updateSelectedList(isSelected: Boolean,anime: AnimeData){
        selectedList = if (isSelected) {
            selectedList - anime
        } else if (selectedList.size<5) {
            selectedList + anime
        } else {
            selectedList
        }

        viewModelScope.launch {
            val user = dao.getUserByName(loggedUser)
            if (user != null) {
                val ids = selectedList.map { it.id }
                dao.updateSelectedIdList(user.id, ids)
            }
        }
    }

    fun searchRecommendations() {
        candidatesList = emptyList()
        val IdsGenres = selectedList
            .flatMap { anime -> anime.genres }
            .map { genre -> genre.id }
            .distinct()
            .chunked(3)
        viewModelScope.launch {

            var preventLimit = 3
            try {

                IdsGenres.forEach{ genres ->
                    val genrequery = genres.joinToString(",")
                    val response = RetrofitClient.apiService.getAnimesByGenres(genres = genrequery)
                    candidatesList = candidatesList + response.data
                    if(preventLimit>0){
                        preventLimit --
                    } else {
                        kotlinx.coroutines.delay(1000)
                        preventLimit = 3
                    }
                }
                candidatesList = candidatesList.filterNot { candidate->
                    selectedList.any {selected -> selected.id ==candidate.id}
                }.toList()
                candidatesList.forEach { candidate ->
                    selectedList.forEach { selected ->
                        val sameThemes = candidate.themes.count { it in selected.themes }
                        val sameStudios = candidate.studios.count { it in selected.studios }
                        val sameGenres = candidate.genres.count { it in selected.genres }

                        if (candidate.rating == selected.rating) {
                            candidate.relevancePoints += 10
                        }
                        val pontosPopularidade = ((candidate.score * candidate.scored_by) / 100000).coerceAtMost(20.0)
                        candidate.relevancePoints += ((sameThemes * 4) + (sameStudios * 3) + (sameGenres * 2) + candidate.score + pontosPopularidade).toInt()
                    }
                }
            } catch (e: Exception) {
                println("Erro ao buscar recomendações: ${e.message}")
            }
            finally {
                candidatesList = candidatesList.distinctBy { it.id }
            }
        }
    }

    suspend fun funGetAnimebyId(ids: List<Int>): List<AnimeData> {
        val result = mutableListOf<AnimeData>()
        var delaycount = 0
        for (id in ids) {
            try {
                val anime = RetrofitClient.apiService.getAnimeById(id)
                println(anime.data)
                result.add(anime.data)
                if(delaycount>=2){delay(1000)
                    delaycount = 0
                } else {
                    delaycount++
                }

            } catch (e: Exception) {

                println("Erro ao buscar o anime $id: ${e.message}")
            }
        }

        return result
    }


    //funções de login e navegação
    var loggedUser by mutableStateOf<String>("")
    private val dao = (application as DataApp).db.dataDao()
    var errorMessage by mutableStateOf<String>("")
    private val _navEvent = Channel<String>()
    val navEvent = _navEvent.receiveAsFlow()


    fun onCheckName(name: String, password: String, confirmpassword: String) {
        if (password != confirmpassword) {
            errorMessage = "Senhas devem ser iguais"
            return
        }
        if (password.length < 8) {
            errorMessage = "Senha deve conter pelo menos 8 caracteres"
            return
        }
        if (password.isEmpty()) {
            errorMessage = "Todos os campos são obrigatórios"
            return
        }
        if (name.isEmpty()) {
            errorMessage = "Todos os campos são obrigatórios"
            return
        }
        if (confirmpassword.isEmpty()) {
            errorMessage = "Todos os campos são obrigatórios"
            return
        }
        if (!password.any { it.isDigit() } || !password.any { it.isLetter() }) {
            errorMessage = "Senha deve conter letras e números"
            return
        }

        viewModelScope.launch {
            try {
                val user = dao.getUserByName(name)
                if (user == null) {
                    errorMessage = ""
                    onSubmitUser(name, password)
                } else {
                    errorMessage = "Usuário já cadastrado"
                }
            } catch (e: Exception) {
                println("Usuário já cadastrado: ${e.message}")
            }
        }
    }

    fun onSubmitUser(name: String,password: String){
        val user = User(0,name, password)
        viewModelScope.launch {
            dao.insertUser(user)
            loggedUser = name
            _navEvent.send("selection")
        }
    }

    fun onLoginUser(name: String, password: String){
        viewModelScope.launch {
            try{
                val user = dao.checkUser(name, password)

                if (user != null) {
                    errorMessage = ""
                    loggedUser = name
                    if(user.selectedIdList.isNotEmpty()) {
                        selectedList = funGetAnimebyId(user.selectedIdList)
                        _navEvent.send("recommendation")
                    } else {
                        _navEvent.send("selection")
                    }
                } else {
                    errorMessage = "Usuário ou senha incorretos"
                }
            } catch(e: Exception) {
                println("Usuário já cadastrado: ${e.message}")
            }

        }
    }

    fun onLogout() {
        selectedList = emptyList()
        viewModelScope.launch {
            errorMessage = ""
            loggedUser = ""
            _navEvent.send("welcome")
        }
    }



}


