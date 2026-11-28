package com.paceo.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.paceo.app.ui.theme.PaceoColors

/** Kalın alt kenarlı koyu kart. */
@Composable
fun PaceoCard(
    modifier: Modifier = Modifier,
    background: Color = PaceoColors.Surface,
    borderColor: Color = PaceoColors.SurfaceBorder,
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = RoundedCornerShape(26.dp)
    Box(modifier = modifier.background(borderColor, shape)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 5.dp)
                .background(background, shape)
                .border(2.dp, borderColor, shape)
                .padding(20.dp),
            content = content,
        )
    }
}
