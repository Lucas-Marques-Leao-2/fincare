package com.example.fincare.ui.explore

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.fincare.ui.components.CardAccommodation

@Composable
fun ExploreScreen(
    navController: NavController,
    viewModel: ExploreViewModel
) {

    val uiState by viewModel.uiState.collectAsState()
    val accommodationsList = uiState.accommodations

    // Obter Context
    // val context = LocalContext.current
    // var accommodationsList = remember { mutableStateListOf<Accommodation>() }

    /** Codigo p/ inserir dados no Banco c/ Suspend Function */
//     LaunchedEffect(Unit) {
//         DatabaseHelper
//             .getInstance(context)
//             .accommodationDao()
//             .insertAll(sampleDataAccommodation)
//     }


    /** Coroutine c/ CoroutineScope.launch */
    // Obter lista de acomodações
    // val scope = CoroutineScope(Dispatchers.IO)
    // val scope = rememberCoroutineScope()
    // scope.launch {
    //     val accommodations = DatabaseHelper
    //         .getInstance(context)
    //         .accommodationDao()
    //         .findAll()
    //     accommodationsList.addAll(accommodations)
    //     Toast.makeText(context, "Carregou hospedagens", Toast.LENGTH_SHORT).show()
    // }

    /** Coroutine c/ LaunchedEffect e withContext(Dispatchers.IO) */
    // LaunchedEffect(Unit) {
    //     withContext(Dispatchers.IO) {
    //         val accommodations = DatabaseHelper
    //             .getInstance(context)
    //             .accommodationDao()
    //             .findAll()
    //         accommodationsList.addAll(accommodations)
    //     }
    // }

    /** Coroutine c/ LaunchedEffect e Suspend Function */
    // LaunchedEffect(Unit) {
    //     val accommodations = DatabaseHelper
    //         .getInstance(context)
    //         .accommodationDao()
    //         .findAllSuspendFunction()
    //     accommodationsList.addAll(accommodations)


    // Exemplo 1: Chamada de API com Retrofit Call (requisição síncrona)
    // withContext(Dispatchers.IO) {
    //     val call: Call<Address> = RetrofitHelper().addressApi.findByCep("57300190")
    //     val response: Response<Address> = call.execute()
    //     Log.i("RESPONSE", "ExploreScreen: ${response.body()}")
    // }

    // Exemplo 2: Chamada de API com Retrofit usando função suspend (coroutines)
    // val address = RetrofitHelper().addressApi.findByCep("57300190")
    // Log.i("RESPONSE", "ExploreScreen: $address")


    // }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }
        } else {
            LazyColumn(modifier = Modifier.padding(innerPadding)) {
                items(accommodationsList) { accommodation ->
                    CardAccommodation(accommodation, navController = navController)
                }
            }
        }
    }
}