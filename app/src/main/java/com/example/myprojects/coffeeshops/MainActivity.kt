package com.example.coffeeshops

import android.graphics.Paint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.internal.composableLambda
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.coffeeshops.ui.theme.CoffeeShopsTheme
import com.example.myprojects.R
import kotlinx.coroutines.launch

data class Cafeteria (
    val imagen: Int,
    val nombre: String,
    val direccion: String,
)

val cafeterias = listOf(
    Cafeteria (R.drawable.images, "Antico Caffè Greco", "St. Italy, Rome"),
    Cafeteria (R.drawable.images1, "Coffee Room", "St. Germany, Berlin"),
    Cafeteria (R.drawable.images2, "Coffee Ibiza", "St. Colon, Madrid"),
    Cafeteria (R.drawable.images3, "Pudding Coffee Ibiza", "St. Diagonal, Barcelona"),
    Cafeteria (R.drawable.images4, "L'Express", "St. Picadilly Circus, London"),
    Cafeteria (R.drawable.images5, "Coffee Corner", "St. Àngel Guimerà, Valencia"),
    Cafeteria (R.drawable.images6, "Sweet Cup", "St. Kinkerstraat, Amsterdam")
)

@Composable
fun CoffeeShopsTheme() {
    MyScaffold()
}

@Composable
fun MyScaffold() {
    Scaffold (
        modifier = Modifier.fillMaxSize(),
        topBar = {
            MyTopAppBar()
        }
    ) { innerPadding ->
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = "Main") {
            composable("Main") {MainScreen(Modifier.padding(innerPadding), navController)}
            composable(
                route = "Cafe/{nombre}",
                arguments = listOf(
                    navArgument("nombre") {type = NavType.StringType}
                )
            ) { backStackEntry ->
                val nombre = backStackEntry.arguments?.getString("nombre")
                CafeScreen(Modifier.padding(innerPadding), navController, nombre)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(modifier: Modifier = Modifier) {
    var menuDesplegado by remember { mutableStateOf(false) }

    TopAppBar (
        title = {Text ("TopAppBar")},
        colors = TopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
            scrolledContainerColor = MaterialTheme.colorScheme.primary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        navigationIcon = {
            IconButton(
                onClick = {/*TODO*/}
            ) {
                Icon(
                    imageVector = Icons.Filled.Menu,
                    contentDescription = "Menú de navegación"
                )
            }
        },
        actions = {
            IconButton(
                onClick = { menuDesplegado = !menuDesplegado }
            ) {
                Icon(
                    imageVector = Icons.Filled.MoreVert,
                    contentDescription = "Más..."
                )
            }
            DropdownMenu(
                expanded = menuDesplegado,
                onDismissRequest = {menuDesplegado = false}
            ) {
                Row {
                    Icon(imageVector = Icons.Filled.Share, contentDescription = "Icono", tint = MaterialTheme.colorScheme.primary)
                    Text(text="Compartir")
                }
                Row {
                    Icon(imageVector = Icons.Filled.Lock, contentDescription = "Icono")
                    Text(text="Álbum")
                }
            }
        }
    )
}

@Composable
fun MainScreen(modifier: Modifier = Modifier, navController: NavHostController) {
    LazyColumn (
        contentPadding = PaddingValues(vertical = 5.dp),
        modifier = modifier.padding(12.dp)
    ) {
        items(cafeterias.size) { i ->
            val cafeteria = cafeterias[i]
            var ratingState by remember {mutableStateOf(0)}

            Card (
                modifier = Modifier.clickable(
                    onClick = {
                        navController.navigate("Cafe/${cafeteria.nombre}")
                    }
                ),
                colors = CardColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                    disabledContainerColor = MaterialTheme.colorScheme.secondary,
                    disabledContentColor = MaterialTheme.colorScheme.onSecondary
                )
            ) {
                Image(
                    painter = painterResource(cafeteria.imagen),
                    contentDescription = "Imagen de la Caftería",
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text=cafeteria.nombre,
                    color = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                Text(
                    text=cafeteria.direccion,
                    color = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                RatingBar(Modifier, ratingState, {ratingState = it})
                HorizontalDivider()
                Button(
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    onClick = {},
                    colors = ButtonColors(
                        containerColor = MaterialTheme.colorScheme.onSecondary,
                        disabledContainerColor = MaterialTheme.colorScheme.onSecondary,
                        contentColor = MaterialTheme.colorScheme.primary,
                        disabledContentColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(text="Reservar")
                }
            }

            Spacer(modifier = Modifier.size(12.dp))
        }
    }
}

@Composable
fun RatingBar(modifier: Modifier = Modifier, rating: Int = 0, onChanged: (Int)->Unit = {}) {
    val max = 10
    Row(
        modifier = modifier.fillMaxWidth()
    ) {
        for(i in 1..max) {
            val icon = if (i <= rating) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondary,
                modifier = Modifier
                    .clickable(onClick = { onChanged(i) })
                    .padding(5.dp)
            )
        }
    }
}

@Composable
fun CafeScreen(modifier: Modifier = Modifier, navController: NavHostController, nombre: String?) {
    val context = LocalContext.current
    val comments = getComments()
    val rvState = rememberLazyStaggeredGridState()
    val coroutineScope = rememberCoroutineScope()
    val showButton by remember {
        derivedStateOf {
            rvState.firstVisibleItemIndex > 0
        }
    }

    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = nombre ?: "ERROR",
            textAlign = TextAlign.Center,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        LazyVerticalStaggeredGrid(
            modifier = Modifier.height(600.dp),
            state = rvState,
            columns = StaggeredGridCells.Fixed(2),
            content = {
                items (comments.size) { i ->
                    val comment = comments[i]
                    Card (
                        modifier = Modifier
                            .fillMaxHeight()
                            .padding(5.dp)
                    ) {
                        Text(
                            text = comment,
                            modifier = Modifier.padding(5.dp)
                        )
                    }
                }
            }
        )

        if (showButton) {
            Button(
                onClick = {
                    coroutineScope.launch { rvState.animateScrollToItem(0) }
                },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(),
            ) {
                Text(text = "Add new comment")
            }
        }
    }
}

fun getComments(): List<String> {
    return listOf(
        "The espresso was strong and smooth, just how I like it!",
        "Loved the cozy atmosphere and friendly baristas.",
        "Great pastries, but the coffee could be a bit hotter.",
        "Perfect spot to work or read — calm and welcoming.",
        "Their cold brew is amazing! Definitely coming back.",
        "Service was quick and the cappuccino was flawless.",
        "They played great music and had comfy seating.",
        "Good value for money and plenty of vegan options.",
        "Tried their seasonal latte — creative and delicious!",
        "Best local coffee shop I’ve found in a while!",
        "The espresso was strong and smooth, just how I like it!",
        "Loved the cozy atmosphere and friendly baristas.",
        "Great pastries, but the coffee could be a bit hotter.",
        "Perfect spot to work or read — calm and welcoming.",
        "Their cold brew is amazing! Definitely coming back.",
        "Service was quick and the cappuccino was flawless.",
        "They played great music and had comfy seating.",
        "Good value for money and plenty of vegan options.",
        "Tried their seasonal latte — creative and delicious!",
        "Best local coffee shop I’ve found in a while!",
        "The espresso was strong and smooth, just how I like it!",
        "Loved the cozy atmosphere and friendly baristas.",
        "Great pastries, but the coffee could be a bit hotter.",
        "Perfect spot to work or read — calm and welcoming.",
        "Their cold brew is amazing! Definitely coming back.",
        "Service was quick and the cappuccino was flawless.",
        "They played great music and had comfy seating.",
        "Good value for money and plenty of vegan options.",
        "Tried their seasonal latte — creative and delicious!",
        "Best local coffee shop I’ve found in a while!",
        "The espresso was strong and smooth, just how I like it!",
        "Loved the cozy atmosphere and friendly baristas.",
        "Great pastries, but the coffee could be a bit hotter.",
        "Perfect spot to work or read — calm and welcoming.",
        "Their cold brew is amazing! Definitely coming back.",
        "Service was quick and the cappuccino was flawless.",
        "They played great music and had comfy seating.",
        "Good value for money and plenty of vegan options.",
        "Tried their seasonal latte — creative and delicious!",
        "Best local coffee shop I’ve found in a while!",
        "The espresso was strong and smooth, just how I like it!",
        "Loved the cozy atmosphere and friendly baristas.",
        "Great pastries, but the coffee could be a bit hotter.",
        "Perfect spot to work or read — calm and welcoming.",
        "Their cold brew is amazing! Definitely coming back.",
        "Service was quick and the cappuccino was flawless.",
        "They played great music and had comfy seating.",
        "Good value for money and plenty of vegan options.",
        "Tried their seasonal latte — creative and delicious!",
        "Best local coffee shop I’ve found in a while!",
        "The espresso was strong and smooth, just how I like it!",
        "Loved the cozy atmosphere and friendly baristas.",
        "Great pastries, but the coffee could be a bit hotter.",
        "Perfect spot to work or read — calm and welcoming.",
        "Their cold brew is amazing! Definitely coming back.",
        "Service was quick and the cappuccino was flawless.",
        "They played great music and had comfy seating.",
        "Good value for money and plenty of vegan options.",
        "Tried their seasonal latte — creative and delicious!",
        "Best local coffee shop I’ve found in a while!",
    )
}
