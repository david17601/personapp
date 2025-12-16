package com.example.personapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {

    val primary = Color(0xFF6750A4)
    val background = Color(0xFFFAF8FC)
    val surface = Color(0xFFF4EFF7)
    val textDark = Color(0xFF4A4458)
    val textLight = Color(0xFF6B6B6B)

    val backStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = backStackEntry?.destination?.route

    fun navigateSingleTop(route: String) {
        navController.navigate(route) {
            launchSingleTop = true
            restoreState = true
            popUpTo(navController.graph.startDestinationId) {
                saveState = true
            }
        }
    }

    Scaffold(
        containerColor = background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Dane osobowe",
                        style = MaterialTheme.typography.titleLarge,
                        color = textLight
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        bottomBar = {
            NavigationBar(containerColor = surface) {
                NavigationBarItem(
                    selected = currentRoute == "add",
                    onClick = { navigateSingleTop("add") },
                    label = { Text("Dodaj") },
                    icon = {}
                )
                NavigationBarItem(
                    selected = currentRoute == "list",
                    onClick = { navigateSingleTop("list") },
                    label = { Text("Lista") },
                    icon = {}
                )
                NavigationBarItem(
                    selected = currentRoute == "delete",
                    onClick = { navigateSingleTop("delete") },
                    label = { Text("Usuń") },
                    icon = {}
                )
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(containerColor = surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Wybierz akcję",
                        style = MaterialTheme.typography.headlineSmall,
                        color = textDark
                    )

                    Spacer(Modifier.height(20.dp))

                    val btnShape = MaterialTheme.shapes.large
                    val btnHeight = 46.dp

                    Button(
                        onClick = { navController.navigate("add") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(btnHeight),
                        shape = btnShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primary,
                            contentColor = Color.White
                        )
                    ) { Text("Dodaj osobę") }

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = { navController.navigate("list") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(btnHeight),
                        shape = btnShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primary,
                            contentColor = Color.White
                        )
                    ) { Text("Wyświetl listę") }

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = { navController.navigate("delete") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(btnHeight),
                        shape = btnShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primary,
                            contentColor = Color.White
                        )
                    ) { Text("Usuń osobę") }
                }
            }
        }
    }
}
