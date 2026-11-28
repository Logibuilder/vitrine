package com.example.vitrine.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import com.example.vitrine.ui.theme.VitrineColors
import com.example.vitrine.ui.theme.VitrineDimens
import com.example.vitrine.ui.theme.VitrineShapes

/**
 * Carte : surface blanche aux grands coins arrondis, sans filet, à peine détachée du fond.
 * Brique de base de tous les écrans.
 * Avec [onClick], toute la carte devient touchable (effet d'appui dessiné par-dessus le fond).
 */
@Composable
fun VitrineCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    onClickLabel: String? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .softShadow()
            .clip(VitrineShapes.Card)
            .background(VitrineColors.Surface)
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClickLabel = onClickLabel, role = Role.Button, onClick = onClick)
                } else {
                    Modifier
                }
            )
            .padding(VitrineDimens.CardPadding),
        content = content,
    )
}

/** Ombre diffuse et légère, qui détache la surface du fond sans l'alourdir. */
internal fun Modifier.softShadow(
    shape: Shape = VitrineShapes.Card,
): Modifier = shadow(
    elevation = 6.dp,
    shape = shape,
    clip = false,
    ambientColor = Color.Black.copy(alpha = 0.02f),
    spotColor = Color.Black.copy(alpha = 0.05f),
)

/** Libellé de section : petit, gris, en casse normale. */
@Composable
fun SectionLabel(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = VitrineColors.TextMuted,
        modifier = modifier,
    )
}

/** État : point de couleur suivi du texte dans la même couleur (ex. « ● En cours »). */
@Composable
fun StatusDot(
    text: String,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .clip(CircleShape)
                .background(color),
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Medium,
            color = color,
            maxLines = 1,
        )
    }
}

/** Petite case arrondie qui porte une icône (comme les cases Date / Time de DocSpot). */
@Composable
fun IconTile(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
    background: Color = VitrineColors.SurfaceMuted,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(size * 0.32f))
            .background(background),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}
