package com.example.myprojects

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.coffeeshops.CafeScreen
import com.example.coffeeshops.CoffeeShopsTheme
import com.example.coffeeshops.MainScreen
import com.example.elsol.ElSolTheme
import com.example.myphotos.MyPhotosTheme
import com.example.myprojects.ui.theme.MyProjectsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            Scaffold(

            ) { innerPadding ->
                val dummyModifier = Modifier.padding(innerPadding)

                NavHost(navController = navController, startDestination = "MyPhotos") {
                    composable("MyPhotos") {
                        MyPhotosTheme()
                    }
                    composable("CoffeeShops") {
                        CoffeeShopsTheme()
                    }
                    composable("ElSol") {
                        ElSolTheme()
                    }
                }
            }

            CoffeeShopsTheme()
        }
    }
}

data class NavigationItem(
    val icon: ImageVector,
    val text: String,
    val route: String
)

val items = listOf(
    NavigationItem(
        Icons.Filled.AccountBox,
        "MyPhotos",
        "MyPhotos"
    ),
    NavigationItem(
        Icons.Filled.Favorite,
        "CoffeShop",
        "CoffeShop"
    ),
    NavigationItem(
        Icons.Filled.Star,
        "MyPhotos",
        "MyPhotos"
    )
)

@Composable
fun BottomNavigationBar(navController: NavHostController){
    NavigationBar {
        items.forEach { i ->
            NavigationBarItem(
                icon = {
                    Icon(
                        i.icon,
                        null
                    )
                },
                label = {Text(i.text)},
                selected = false,
                onClick = {
                    navController.navigate(i.route)
                }
            )
        }
    }
}