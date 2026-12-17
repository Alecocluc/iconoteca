package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Preview: ImageVector
    get() {
        if (_Preview != null) {
            return _Preview!!
        }
        _Preview = ImageVector.Builder(
            name = "Preview",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 260f)
                lineTo(180f, 260f)
                lineTo(180f, 780f)
                close()
                moveTo(337f, 631.85f)
                quadTo(274f, 588.7f, 245f, 519.85f)
                quadTo(274f, 451f, 336.96f, 408f)
                quadTo(399.92f, 365f, 479.96f, 365f)
                quadTo(560f, 365f, 623f, 408.15f)
                quadTo(686f, 451.3f, 715f, 520.15f)
                quadTo(686f, 589f, 623.04f, 632f)
                quadTo(560.08f, 675f, 480.04f, 675f)
                quadTo(400f, 675f, 337f, 631.85f)
                close()
                moveTo(584.95f, 597.17f)
                quadTo(632.9f, 569.35f, 660f, 520f)
                quadTo(632.9f, 470.65f, 584.95f, 442.83f)
                quadTo(537f, 415f, 480f, 415f)
                quadTo(423f, 415f, 375.05f, 442.83f)
                quadTo(327.1f, 470.65f, 300f, 520f)
                quadTo(327.1f, 569.35f, 375.05f, 597.17f)
                quadTo(423f, 625f, 480f, 625f)
                quadTo(537f, 625f, 584.95f, 597.17f)
                close()
                moveTo(480f, 520f)
                close()
                moveTo(515.5f, 555.38f)
                quadTo(530f, 540.76f, 530f, 519.88f)
                quadTo(530f, 499f, 515.38f, 484.5f)
                quadTo(500.76f, 470f, 479.88f, 470f)
                quadTo(459f, 470f, 444.5f, 484.62f)
                quadTo(430f, 499.24f, 430f, 520.12f)
                quadTo(430f, 541f, 444.62f, 555.5f)
                quadTo(459.24f, 570f, 480.12f, 570f)
                quadTo(501f, 570f, 515.5f, 555.38f)
                close()
            }
        }.build()
        return _Preview!!
    }

@Suppress("ObjectPropertyName")
private var _Preview: ImageVector? = null
