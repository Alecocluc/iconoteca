package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GppMaybe: ImageVector
    get() {
        if (_GppMaybe != null) {
            return _GppMaybe!!
        }
        _GppMaybe = ImageVector.Builder(
            name = "GppMaybe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(504f, 616f)
                quadTo(514f, 606f, 514f, 592f)
                quadTo(514f, 578f, 504f, 568f)
                quadTo(494f, 558f, 480f, 558f)
                quadTo(466f, 558f, 456f, 568f)
                quadTo(446f, 578f, 446f, 592f)
                quadTo(446f, 606f, 456f, 616f)
                quadTo(466f, 626f, 480f, 626f)
                quadTo(494f, 626f, 504f, 616f)
                close()
                moveTo(501.5f, 483.37f)
                quadTo(510f, 474.75f, 510f, 462f)
                lineTo(510f, 315f)
                quadTo(510f, 302.25f, 501.32f, 293.62f)
                quadTo(492.65f, 285f, 479.82f, 285f)
                quadTo(467f, 285f, 458.5f, 293.62f)
                quadTo(450f, 302.25f, 450f, 315f)
                lineTo(450f, 462f)
                quadTo(450f, 474.75f, 458.68f, 483.37f)
                quadTo(467.35f, 492f, 480.18f, 492f)
                quadTo(493f, 492f, 501.5f, 483.37f)
                close()
                moveTo(470.12f, 875f)
                quadTo(465.56f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 436.89f)
                lineTo(160f, 241f)
                quadTo(160f, 221.74f, 170.88f, 206.34f)
                quadTo(181.75f, 190.93f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778.25f, 190.93f, 789.13f, 206.34f)
                quadTo(800f, 221.74f, 800f, 241f)
                lineTo(800f, 436.89f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494.44f, 874f, 489.88f, 875f)
                quadTo(485.32f, 876f, 480f, 876f)
                quadTo(474.68f, 876f, 470.12f, 875f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _GppMaybe!!
    }

@Suppress("ObjectPropertyName")
private var _GppMaybe: ImageVector? = null
