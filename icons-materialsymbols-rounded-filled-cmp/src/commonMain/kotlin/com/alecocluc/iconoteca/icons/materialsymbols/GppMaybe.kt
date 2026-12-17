package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GppMaybe: ImageVector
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
                moveTo(501.5f, 483.5f)
                quadTo(510f, 475f, 510f, 462f)
                lineTo(510f, 315f)
                quadTo(510f, 302f, 501.5f, 293.5f)
                quadTo(493f, 285f, 480f, 285f)
                quadTo(467f, 285f, 458.5f, 293.5f)
                quadTo(450f, 302f, 450f, 315f)
                lineTo(450f, 462f)
                quadTo(450f, 475f, 458.5f, 483.5f)
                quadTo(467f, 492f, 480f, 492f)
                quadTo(493f, 492f, 501.5f, 483.5f)
                close()
                moveTo(470.5f, 875f)
                quadTo(466f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 437f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494f, 874f, 489.5f, 875f)
                quadTo(485f, 876f, 480f, 876f)
                quadTo(475f, 876f, 470.5f, 875f)
                close()
            }
        }.build()
        return _GppMaybe!!
    }

@Suppress("ObjectPropertyName")
private var _GppMaybe: ImageVector? = null
