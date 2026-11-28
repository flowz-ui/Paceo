package com.paceo.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.paceo.app.ui.theme.PaceoColors
import java.util.Locale

/** Kalın alt kenarlı turuncu ana buton. */
@Composable
fun PaceoButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(58.dp)
            .clip(shape)
            .background(PaceoColors.OrangeDark)
            .clickable(role = Role.Button, onClick = onClick),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(53.dp)
                .background(PaceoColors.Orange, shape),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = text.uppercase(Locale("tr", "TR")),
                color = Color.White,
                style = MaterialTheme.typography.labelLarge,
            )
        }
    }
}
