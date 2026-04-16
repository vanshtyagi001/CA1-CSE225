package com.example.semsixcaone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.semsixcaone.ui.theme.SemSixCAoneTheme

class PatientProfile : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val name=intent.getStringExtra("name")
        val age=intent.getStringExtra("age")
        val disease=intent.getStringExtra("disease")

        setContent {
            SemSixCAoneTheme {
                PatientProfileScreen(name, age, disease)
            }
        }
    }
}

@Composable
fun PatientProfileScreen(name: String?, age: String?, disease: String?) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Patient Screen")
        Text("Name : $name")
        Text("Age : $age")
        Text("Disease: $disease")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    SemSixCAoneTheme {
        PatientProfileScreen("Raju", "23", "Blood Pressure")
    }
}