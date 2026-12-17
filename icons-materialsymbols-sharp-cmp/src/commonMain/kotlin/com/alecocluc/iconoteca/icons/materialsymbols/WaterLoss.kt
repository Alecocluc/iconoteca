package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WaterLoss: ImageVector
    get() {
        if (_WaterLoss != null) {
            return _WaterLoss!!
        }
        _WaterLoss = ImageVector.Builder(
            name = "WaterLoss",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(262f, 820f)
                lineTo(698f, 820f)
                lineTo(715f, 670f)
                lineTo(697f, 670f)
                quadTo(660f, 670f, 629f, 664.5f)
                quadTo(598f, 659f, 544f, 644f)
                quadTo(519f, 637f, 494.5f, 633.5f)
                quadTo(470f, 630f, 444f, 630f)
                quadTo(392f, 630f, 342f, 644.5f)
                quadTo(292f, 659f, 247f, 685f)
                lineTo(262f, 820f)
                close()
                moveTo(240f, 620f)
                quadTo(287f, 596f, 339f, 583f)
                quadTo(391f, 570f, 444f, 570f)
                quadTo(474f, 570f, 503.5f, 574f)
                quadTo(533f, 578f, 560f, 586f)
                quadTo(611f, 600f, 638f, 605f)
                quadTo(665f, 610f, 696f, 610f)
                lineTo(721f, 610f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(240f, 620f)
                close()
                moveTo(208f, 880f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(752f, 880f)
                lineTo(208f, 880f)
                close()
                moveTo(262f, 820f)
                lineTo(247f, 820f)
                lineTo(715f, 820f)
                lineTo(262f, 820f)
                close()
            }
        }.build()
        return _WaterLoss!!
    }

@Suppress("ObjectPropertyName")
private var _WaterLoss: ImageVector? = null
