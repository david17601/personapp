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
import kotlinx.coroutines.launch
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeletePersonScreen(navController: NavController) {
    val context = LocalContext.current
    val dao = AppDatabase.getDatabase(context).personDao()
    val scope = rememberCoroutineScope()
    var persons by remember { mutableStateOf<List<Person>>(emptyList()) }

    fun refresh() {
        scope.launch { persons = dao.getAll() }
    }

    LaunchedEffect(Unit) { refresh() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Usuń osobę") },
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
                Text("Nie ma nic do usunięcia.")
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
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${p.firstName} ${p.lastName}", style = MaterialTheme.typography.titleMedium)
                                Spacer(Modifier.height(4.dp))
                                Text("Tel.: ${p.phone}")
                            }

                            Spacer(Modifier.width(12.dp))

                            OutlinedButton(
                                onClick = {
                                    scope.launch {
                                        dao.delete(p)
                                        refresh()
                                    }
                                }
                            ) {
                                Text("Usuń")
                            }
                        }
                    }
                }
            }
        }
    }
}
