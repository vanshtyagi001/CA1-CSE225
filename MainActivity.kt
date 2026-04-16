package com.example.semsixcaone

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.semsixcaone.ui.theme.SemSixCAoneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SemSixCAoneTheme {
                DashboardWithMenu()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardWithMenu() {
    var isExpanded by remember { mutableStateOf(false) }
    val totalOptions = listOf("Patient Profile", "Billing", "Appointments")
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") },
                actions = {
                    IconButton(onClick = { isExpanded = true }) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "MenuIcon"
                        )
                    }

                    DropdownMenu(
                        expanded = isExpanded,
                        onDismissRequest = { isExpanded = false }
                    ) {
                        totalOptions.forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item) },
                                onClick = {
                                    isExpanded = false

                                    if (item == "Patient Profile") {
                                        val intent = Intent(context, PatientProfile::class.java)
                                        intent.putExtra("name", "Raju")
                                        intent.putExtra("age", "23")
                                        intent.putExtra("disease", "Blood Pressure")
                                        context.startActivity(intent)
                                    }
                                }
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Text(
            text = "You are on Dashboard",
            modifier = Modifier.padding(padding)
        )
    }
}