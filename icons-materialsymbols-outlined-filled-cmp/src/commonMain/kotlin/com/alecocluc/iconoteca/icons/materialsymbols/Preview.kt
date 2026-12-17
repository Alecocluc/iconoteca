package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Preview: ImageVector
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
                moveTo(444.5f, 555.38f)
                quadTo(430f, 540.76f, 430f, 519.88f)
                quadTo(430f, 499f, 444.62f, 484.5f)
                quadTo(459.24f, 470f, 480.12f, 470f)
                quadTo(501f, 470f, 515.5f, 484.62f)
                quadTo(530f, 499.24f, 530f, 520.12f)
                quadTo(530f, 541f, 515.38f, 555.5f)
                quadTo(500.76f, 570f, 479.88f, 570f)
                quadTo(459f, 570f, 444.5f, 555.38f)
                close()
                moveTo(537f, 577f)
                quadTo(560f, 554f, 560f, 520f)
                quadTo(560f, 486f, 537f, 463f)
                quadTo(514f, 440f, 480f, 440f)
                quadTo(446f, 440f, 423f, 463f)
                quadTo(400f, 486f, 400f, 520f)
                quadTo(400f, 554f, 423f, 577f)
                quadTo(446f, 600f, 480f, 600f)
                quadTo(514f, 600f, 537f, 577f)
                close()
            }
        }.build()
        return _Preview!!
    }

@Suppress("ObjectPropertyName")
private var _Preview: ImageVector? = null
