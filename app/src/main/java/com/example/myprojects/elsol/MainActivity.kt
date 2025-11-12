package com.example.elsol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.internal.composableLambda
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.elsol.ui.theme.ElSolTheme
import com.example.myprojects.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ElSolTheme() {
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutine = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val navController = rememberNavController()

    ModalNavigationDrawer(
        modifier = Modifier
            .statusBarsPadding(),
        drawerState = drawerState,
        drawerContent = { MyDrawer(navController) }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            },
            bottomBar = { MainBottomAppBar(coroutine, drawerState) }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = "Main"
            ) {
                composable ("Main") {
                    MainScreen(
                        modifier = Modifier.padding(innerPadding),
                        onCardClick = {
                            coroutine.launch {
                                snackbarHostState.showSnackbar(
                                    "Has pulsado $it"
                                )
                            }
                        }
                    )
                }
                composable ("Info") {
                    InfoScreen(
                        modifier = Modifier.padding(innerPadding),
                        navController = navController
                    )
                }
            }


        }
    }
}

data class Entrada(
    @DrawableRes val image: Int,
    val text: String
)



@Composable
fun MainScreen(modifier: Modifier = Modifier, onCardClick: (String)->Unit) {
    val entradas = remember {
        mutableStateListOf(
            Entrada(R.drawable.corona_solar, "Corona Solar"),
            Entrada(R.drawable.erupcionsolar, "Erupción Solar"),
            Entrada(R.drawable.espiculas, "Espículas"),
            Entrada(R.drawable.filamentos, "Filamentos"),
            Entrada(R.drawable.magnetosfera, "Magnetosfera"),
            Entrada(R.drawable.manchasolar, "Mancha Solar")
        )
    }

    LazyVerticalGrid(
        modifier = modifier.fillMaxSize(),
        columns = GridCells.Fixed(2),
        content = {
            items (entradas.size) { i ->
                var expanded by remember { mutableStateOf(false) }
                val entrada = entradas[i]

                Card (
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable(
                            onClick = {
                                onCardClick(entrada.text)
                            }
                        )
                        .padding(5.dp)
                ) {
                    Image(
                        painter = painterResource(entrada.image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.height(300.dp)
                    )

                    Row (
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text (text=entrada.text)
                        Icon(
                            modifier = Modifier.clickable(
                                onClick = {expanded = !expanded}
                            ),
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = null
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = {expanded = false}
                        ) {
                            DropdownMenuItem(
                                text = { Text ("copiar") },
                                onClick = {
                                    entradas.add(
                                        entradas.indexOf(entrada),
                                        Entrada(entrada.image, entrada.text)
                                    )
                                    expanded = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text ("eliminar") },
                                onClick = {
                                    entradas.remove(entrada)
                                }
                            )
                        }
                    }
                }
            }
        }
    )
}

@Composable
fun MainBottomAppBar(coroutine: CoroutineScope, drawerState: DrawerState) {
    var likes by remember { mutableIntStateOf(0) }

    BottomAppBar (
        actions = {
            IconButton(
                onClick = {
                    coroutine.launch { drawerState.open() }
                }
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
            }

            BadgedBox(
                badge = {
                    Badge {
                        Text (text = likes.toString())
                    }
                },
                modifier = Modifier.padding(10.dp)
            ) {
                IconButton(
                    onClick = { likes++ }
                ) {
                    Icon(
                        Icons.Filled.Favorite,
                        null
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {},
                containerColor = BottomAppBarDefaults.bottomAppBarFabColor,
                elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation()
            ) {
                Icon(Icons.Filled.Add, null)
            }
        }
    )
}

@Composable
fun MyDrawer(navController: NavHostController) {
    ModalDrawerSheet (
        modifier = Modifier.fillMaxWidth(0.8f)
    ) {
        Image(
            modifier = Modifier.aspectRatio(1f),
            painter = painterResource(R.drawable.erupcionsolar),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )

        Column (
            modifier = Modifier.padding(start = 10.dp)
        ) {
            NavigationDrawerItem(
                label = {
                    Row  {
                        Icon(Icons.Filled.Build, null)
                        Text("Build")
                    }
                },
                selected = false,
                onClick = {}
            )

            NavigationDrawerItem(
                label = {
                    Row  {
                        Icon(Icons.Filled.Info, null)
                        Text("Info")
                    }
                },
                selected = false,
                onClick = {
                    navController.navigate("Info")
                }
            )

            NavigationDrawerItem(
                label = {
                    Row  {
                        Icon(Icons.Filled.Email, null)
                        Text("Email")
                    }
                },
                selected = false,
                onClick = {}
            )
        }
    }
}

@Composable
fun InfoScreen(modifier: Modifier = Modifier, navController: NavHostController){
    var currentProgress by remember { mutableFloatStateOf(0f) }
    var loading by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    Column (
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button (
            modifier = Modifier.align(Alignment.CenterHorizontally),
            onClick = {
                loading = true
                coroutineScope.launch {
                    loadProgress { progress ->
                        currentProgress = progress
                    }
                    loading = false
                }
            },
            enabled = !loading,
        ) {
            Text(
                text = "Download more info"
            )
        }

        if (loading) {
            CircularProgressIndicator(
                progress = { currentProgress },
                modifier = Modifier.size(50.dp).align(Alignment.CenterHorizontally)
            )
        }
    }
}

suspend fun loadProgress(updateProgress: (Float)->Unit) {
    for (i in 1..100) {
        updateProgress(i.toFloat() / 100)
        delay(30)
    }
}
