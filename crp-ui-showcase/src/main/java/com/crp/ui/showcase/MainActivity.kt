package com.crp.ui.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.crp.ui.components.*
import com.crp.ui.core.CRPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var selected by remember { mutableStateOf("Overview") }
            var enabled by remember { mutableStateOf(true) }
            var input by remember { mutableStateOf("") }
            var dark by remember { mutableStateOf(true) }
            CRPTheme(darkTheme = dark) {
                Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("CRP UI", style = MaterialTheme.typography.headlineMedium)
                            Text("Design Beyond Limits.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(checked = dark, onCheckedChange = { dark = it })
                    }
                    CRPCard(padding = 18.dp) {
                        CRPSectionHeader("Welcome to CRP UI", "A reusable design language for any app")
                        Spacer(Modifier.height(14.dp))
                        Text("Premium surfaces. Thoughtful spacing. Clear hierarchy.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(12.dp))
                        CRPPrimaryButton("Primary action", onClick = {})
                    }
                    CRPSectionHeader("Buttons", "Clear action hierarchy")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CRPPrimaryButton("Continue", onClick = {})
                        CRPSecondaryButton("Learn more", onClick = {})
                    }
                    CRPSectionHeader("Chips", "Selectable filters and categories")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Overview", "Activity", "Reports").forEach { label ->
                            CRPChip(label, selected == label, { selected = label })
                        }
                    }
                    CRPSectionHeader("Inputs", "Consistent fields")
                    CRPTextField(input, { input = it }, "Workspace name", placeholder = "Enter a name")
                    CRPSectionHeader("Status", "Semantic indicators")
                    Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                        CRPStatusBadge("Connected", CRPStatus.SUCCESS)
                        CRPStatusBadge("Pending", CRPStatus.WARNING)
                    }
                    CRPCard {
                        CRPSectionHeader("Preference", "A reusable row can be composed from Material controls")
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text("Enable notifications", Modifier.weight(1f))
                            Switch(checked = enabled, onCheckedChange = { enabled = it })
                        }
                    }
                }
            }
        }
    }
}
