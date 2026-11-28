package com.paceo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.paceo.app.ui.components.FlameTier
import com.paceo.app.ui.components.PaceoButton
import com.paceo.app.ui.components.PaceoCard
import com.paceo.app.ui.components.SnowflakeIcon
import com.paceo.app.ui.components.StreakFlame
import com.paceo.app.ui.components.WeekDot
import com.paceo.app.ui.theme.PaceoColors

/** Haftalık seri ekranı. Şimdilik örnek verilerle çalışır. */
@Composable
fun StreakScreen(
    weeks: Int = 12,
    doneThisWeek: Int = 0,
    weeklyGoal: Int = 1,
    freezes: Int = 1,
    onJoinMeetup: () -> Unit = {},
) {
    val tier = FlameTier.forWeeks(weeks)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PaceoColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Text(
            text = "Hazır mısın?",
            style = MaterialTheme.typography.headlineLarge,
            color = PaceoColors.TextPrimary,
        )

        PaceoCard(modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                StreakFlame(tier = tier, modifier = Modifier.size(88.dp))
                Column {
                    Text(
                        text = weeks.toString(),
                        fontSize = 64.sp,
                        fontWeight = FontWeight.Black,
                        color = tier.number,
                    )
                    Text(
                        text = "haftalık seri",
                        style = MaterialTheme.typography.titleMedium,
                        color = PaceoColors.TextSecondary,
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                // Son 7 hafta: ilk 6 tamam, sonuncusu bu hafta.
                repeat(7) { index -> WeekDot(done = index < 6) }
            }

            Spacer(Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Bu hafta: $doneThisWeek / $weeklyGoal koşu",
                    style = MaterialTheme.typography.bodyMedium,
                    color = PaceoColors.TextSecondary,
                )
                Row(
                    modifier = Modifier
                        .background(PaceoColors.SkyBackground, RoundedCornerShape(14.dp))
                        .border(2.dp, PaceoColors.SkyBorder, RoundedCornerShape(14.dp))
                        .padding(start = 8.dp, end = 12.dp, top = 5.dp, bottom = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    SnowflakeIcon(Modifier.size(22.dp))
                    Text(
                        text = "$freezes dondurma hakkı",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PaceoColors.Sky,
                    )
                }
            }
        }

        PaceoButton(text = "Buluşmaya katıl", onClick = onJoinMeetup)
    }
}
