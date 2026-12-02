package com.crp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.crp.ui.core.LocalCRPTokens

enum class CRPStatus { SUCCESS, WARNING, ERROR, NEUTRAL }

@Composable
fun CRPStatusBadge(text: String, status: CRPStatus, modifier: Modifier = Modifier) {
    val tokens = LocalCRPTokens.current
    val color = when (status) {
        CRPStatus.SUCCESS -> tokens.success
        CRPStatus.WARNING -> tokens.warning
        CRPStatus.ERROR -> tokens.error
        CRPStatus.NEUTRAL -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
        androidx.compose.foundation.layout.Box(Modifier.size(7.dp).clip(CircleShape).background(color))
        Text(text, color = color, style = MaterialTheme.typography.labelMedium)
    }
}
