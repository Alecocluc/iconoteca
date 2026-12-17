package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Battery1Bar: ImageVector
    get() {
        if (_Battery1Bar != null) {
            return _Battery1Bar!!
        }
        _Battery1Bar = ImageVector.Builder(
            name = "Battery1Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 880f)
                quadTo(297.25f, 880f, 288.63f, 871.37f)
                quadTo(280f, 862.75f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161.25f, 288.63f, 152.62f)
                quadTo(297.25f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 110f)
                quadTo(400f, 97.25f, 408.63f, 88.62f)
                quadTo(417.25f, 80f, 430f, 80f)
                lineTo(530f, 80f)
                quadTo(542.75f, 80f, 551.38f, 88.62f)
                quadTo(560f, 97.25f, 560f, 110f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(662.75f, 144f, 671.38f, 152.62f)
                quadTo(680f, 161.25f, 680f, 174f)
                lineTo(680f, 850f)
                quadTo(680f, 862.75f, 671.38f, 871.37f)
                quadTo(662.75f, 880f, 650f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(340f, 732f)
                lineTo(620f, 732f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 732f)
                close()
            }
        }.build()
        return _Battery1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Battery1Bar: ImageVector? = null
