package com.example.firebase_jetpack_copmse

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.google.firebase.Firebase
import com.google.firebase.database.database

@Composable
fun HomeScreen() {
    val database = Firebase.database
    val myRef = database.getReference("massage")

    var nameText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(value =nameText , onValueChange = {
            nameText=it
        }, placeholder = {
            Text(text = "Enter Name")
        })

        Button(onClick = {
            myRef.setValue(nameText)
        }) {
            Text(text = "Submit ")
        }

    }
}

@Composable
fun HomeScreen1() {
    val database = Firebase.database
    val myRef = database.getReference("users")

    var nameText1 by remember { mutableStateOf("") }

    val database1 = Firebase.database
    val myRef1 = database1.getReference("massage")

    var nameText by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(value =nameText1 , onValueChange = {
            nameText1=it
        }, placeholder = {
            Text(text = "Enter Name")
        })

        Button(onClick = {
            myRef1.setValue(nameText1)
        }) {
            Text(text = "Submit ")
        }

        TextField(
            value = nameText,
            onValueChange = { nameText = it },
            placeholder = { Text(text = "Enter Name") }
        )

        Button(onClick = {
            if (nameText.isNotEmpty()) {
                val newUserRef = myRef.push()

                newUserRef.setValue(
                    mapOf(
                        "name" to nameText,
                        "timestamp" to System.currentTimeMillis()
                    )
                )
                nameText = ""
            }
        }) {
            Text(text = "Submit")
        }
    }
}
