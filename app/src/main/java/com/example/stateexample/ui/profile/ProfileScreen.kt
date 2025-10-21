package com.example.stateexample.ui.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.stateexample.ui.profile.components.ProfileDisplay
import com.example.stateexample.ui.profile.components.ProfileTextField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = viewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mon Profil") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Affichage du profil
            ProfileDisplay(
                firstName = viewModel.firstName.value,
                lastName = viewModel.lastName.value,
                age = viewModel.age.value,
                profession = viewModel.profession.value
            )

            // Champs de saisie
            ProfileTextField(
                value = viewModel.firstName.value,
                onValueChange = { viewModel.firstName.value = it },
                label = "Prénom"
            )

            ProfileTextField(
                value = viewModel.lastName.value,
                onValueChange = { viewModel.lastName.value = it },
                label = "Nom"
            )

            ProfileTextField(
                value = viewModel.age.value,
                onValueChange = { viewModel.age.value = it },
                label = "Âge"
            )

            ProfileTextField(
                value = viewModel.profession.value,
                onValueChange = { viewModel.profession.value = it },
                label = "Profession"
            )

            // Bouton de réinitialisation
            Button(
                onClick = viewModel::resetProfile,
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Text("Tout effacer")
            }
        }
    }
}