package com.example.nammarastehealth.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen() {

    val context = LocalContext.current

    var location by remember {
        mutableStateOf("")
    }

    var goodRoads by remember {
        mutableStateOf(18)
    }

    var mediumRoads by remember {
        mutableStateOf(5)
    }

    var poorRoads by remember {
        mutableStateOf(7)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Namma-Raste Health",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Good Roads: $goodRoads",
                    color = Color.Green,
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Medium Roads: $mediumRoads",
                    color = Color(0xFFFFC107),
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Poor Roads: $poorRoads",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = location,
            onValueChange = {
                location = it
            },
            label = {
                Text("Enter Road / Location")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (location.lowercase() == "kolar") {
                    mediumRoads++
                }

                if (location.lowercase() == "mysore") {
                    goodRoads++
                }

                if (location.lowercase() == "shivamogga") {
                    poorRoads++
                }

                val place =
                    if (location.isEmpty())
                        "Majestic Bengaluru"
                    else
                        location

                val gmmIntentUri = Uri.parse(
                    "geo:0,0?q=$place"
                )

                val mapIntent = Intent(
                    Intent.ACTION_VIEW,
                    gmmIntentUri
                )

                mapIntent.setPackage(
                    "com.google.android.apps.maps"
                )

                context.startActivity(mapIntent)
            }
        ) {

            Text(text = "Open Map")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                val reportUri = Uri.parse(
                    "https://docs.google.com/forms/d/e/1FAIpQLSeDTqMt6JaH0V_hnoK4KnWk1mo1KOL_nOcGFnYNlwOB34mMJg/viewform?usp=publish-editor"
                )

                val reportIntent = Intent(
                    Intent.ACTION_VIEW,
                    reportUri
                )

                context.startActivity(reportIntent)
            }
        ) {

            Text(text = "Report Damage")
        }
    }
}