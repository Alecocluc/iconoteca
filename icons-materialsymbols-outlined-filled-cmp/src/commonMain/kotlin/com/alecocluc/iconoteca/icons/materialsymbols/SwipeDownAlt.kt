package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SwipeDownAlt: ImageVector
    get() {
        if (_SwipeDownAlt != null) {
            return _SwipeDownAlt!!
        }
        _SwipeDownAlt = ImageVector.Builder(
            name = "SwipeDownAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(319f, 719f)
                lineTo(361f, 677f)
                lineTo(450f, 766f)
                lineTo(450f, 559f)
                quadTo(381f, 545f, 330.5f, 493.5f)
                quadTo(280f, 442f, 280f, 360f)
                quadTo(280f, 277f, 338.5f, 218.5f)
                quadTo(397f, 160f, 480f, 160f)
                quadTo(563f, 160f, 621.5f, 218.5f)
                quadTo(680f, 277f, 680f, 360f)
                quadTo(680f, 442f, 629.5f, 493.5f)
                quadTo(579f, 545f, 510f, 559f)
                lineTo(510f, 766f)
                lineTo(599f, 677f)
                lineTo(641f, 719f)
                lineTo(480f, 880f)
                close()
            }
        }.build()
        return _SwipeDownAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDownAlt: ImageVector? = null
