package com.example.hw3_4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hw3_4.ui.theme.Hw34Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Hw34Theme {
                ScaffoldExample()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldExample() {
    // Snackbar state for showing messages
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    // Track selected bottom navigation item
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf("Home", "Settings", "Profile")
    val icons = listOf(Icons.Default.Home, Icons.Default.Settings, Icons.Default.Person)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CS5001-HW3 Q4") }
            )
        },
        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, label ->
                    NavigationBarItem(
                        // highlight selected item
                        selected = selectedItem == index,
                        // update selection
                        onClick = { selectedItem = index },
                        icon = { Icon(icons[index], contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    // Show snackbar when FAB is clicked
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("FAB clicked")
                    }
                }
            ) {
                Text("*")
            }
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        // Main screen content
        Text(
            text = "You are in ${items[selectedItem]}",
            modifier = Modifier
                // Apply innerPadding to avoid overlap
                .padding(innerPadding)
                .padding(20.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ScaffoldExamplePreview() {
    Hw34Theme {
        ScaffoldExample()
    }
}
