package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SplitscreenAdd: ImageVector
    get() {
        if (_SplitscreenAdd != null) {
            return _SplitscreenAdd!!
        }
        _SplitscreenAdd = ImageVector.Builder(
            name = "SplitscreenAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 427f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 427f)
                lineTo(120f, 427f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 532f)
                lineTo(840f, 532f)
                lineTo(840f, 625f)
                quadTo(829f, 623f, 819.5f, 621.5f)
                quadTo(810f, 620f, 800f, 620f)
                quadTo(725f, 620f, 672.5f, 672.5f)
                quadTo(620f, 725f, 620f, 800f)
                quadTo(620f, 811f, 621f, 821f)
                quadTo(622f, 831f, 624f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(780f, 920f)
                lineTo(780f, 840f)
                lineTo(700f, 840f)
                lineTo(700f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 700f)
                lineTo(840f, 700f)
                lineTo(840f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 920f)
                lineTo(780f, 920f)
                close()
            }
        }.build()
        return _SplitscreenAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenAdd: ImageVector? = null
