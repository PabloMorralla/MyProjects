package com.example.myprojects

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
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
import com.example.myphotos.MyPhotosTheme
import com.example.myprojects.ui.theme.MyProjectsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyProjectsTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    MyPhotosTheme(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Test(){
    Text(text="Hola")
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
fun BottomNavigationBar(){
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
                onClick = {}
            )
        }
    }
}