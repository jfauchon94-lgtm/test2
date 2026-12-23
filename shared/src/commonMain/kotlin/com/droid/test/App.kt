package com.droid.test

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.style.checked
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.unit.dp
import kotlin.OptIn

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun App() {
    var checked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Indicateur de chargement expressif
        LoadingIndicator()

        // 2. Barre de progression ondulée (Wavy)
        LinearWavyProgressIndicator(
            progress = { 0.65f },
            modifier = Modifier.fillMaxWidth()
        )

        // 3. Bouton bascule avec formes expressives
        ToggleButton(
            checked = checked,
            onCheckedChange = { checked = it },
            shapes = ToggleButtonDefaults.shapes()
        ) {
            Text(if (checked) "Activé" else "Activer")
        }

        // 4. Bouton scindé (SplitButton)
        SplitButtonLayout(
            leadingButton = {
                SplitButtonDefaults.LeadingButton(
                onClick = { /* Action principale */ }
                ) {
                    Text("Valider")
                }
            },
            trailingButton = {
                SplitButtonDefaults.TrailingButton(
                checked = checked,
                onCheckedChange = { checked = it }
                ) {
                    Text("v")
                }
            }
        )
    }
}
