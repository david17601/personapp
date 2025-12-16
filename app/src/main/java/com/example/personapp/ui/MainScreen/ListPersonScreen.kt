package com.example.personapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.personapp.data.AppDatabase
import com.example.personapp.data.Person
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListPersonScreen(navController: NavController) {
    val context = LocalContext.current
    val dao = AppDatabase.getDatabase(context).personDao()
    var persons by remember { mutableStateOf<List<Person>>(emptyList()) }

    LaunchedEffect(Unit) { persons = dao.getAll() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Lista osób") },
                navigationIcon = {
                    TextButton(onClick = { navController.popBackStack() }) { Text("Wstecz") }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors()
            )
        }
    ) { padding ->
        if (persons.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Text("Brak zapisanych osób.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(persons) { p ->
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.extraLarge
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("${p.firstName} ${p.lastName}", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(6.dp))
                            Text("Ur.: ${p.birthDate}")
                            Text("Tel.: ${p.phone}")
                            Text("E-mail: ${p.email}")
                            Text("Adres: ${p.address}")
                        }
                    }
                }
            }
        }
    }
}
