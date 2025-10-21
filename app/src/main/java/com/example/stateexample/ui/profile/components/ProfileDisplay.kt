package com.example.stateexample.ui.profile.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp


@Composable
fun ProfileDisplay(
    firstName: String,
    lastName: String,
    age: String,
    profession: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Votre Profil",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = buildDisplayText(firstName, lastName, age, profession),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }
    }
}

private fun buildDisplayText(
    firstName: String,
    lastName: String,
    age: String,
    profession: String
): String {
    return when {
        firstName.isNotEmpty() && lastName.isNotEmpty() && age.isNotEmpty() && profession.isNotEmpty() ->
            "Bonjour $firstName $lastName !\nVous avez $age ans.\nVous êtes $profession."

        firstName.isNotEmpty() && lastName.isNotEmpty() && age.isNotEmpty() ->
            "Bonjour $firstName $lastName !\nVous avez $age ans."

        firstName.isNotEmpty() && lastName.isNotEmpty() ->
            "Bonjour $firstName $lastName !"

        firstName.isNotEmpty() ->
            "Bonjour $firstName !"

        else -> "Commencez à remplir votre profil !"
    }
}
