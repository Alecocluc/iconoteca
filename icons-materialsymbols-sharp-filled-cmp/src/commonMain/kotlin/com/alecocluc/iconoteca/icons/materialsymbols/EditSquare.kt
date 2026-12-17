package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EditSquare: ImageVector
    get() {
        if (_EditSquare != null) {
            return _EditSquare!!
        }
        _EditSquare = ImageVector.Builder(
            name = "EditSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 600f)
                lineTo(360f, 430f)
                lineTo(784f, 6f)
                lineTo(952f, 176f)
                lineTo(530f, 600f)
                lineTo(360f, 600f)
                close()
                moveTo(800f, 245f)
                lineTo(868f, 175f)
                lineTo(784f, 91f)
                lineTo(715f, 160f)
                lineTo(800f, 245f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(585f, 120f)
                lineTo(300f, 405f)
                lineTo(300f, 660f)
                lineTo(552f, 660f)
                lineTo(840f, 372f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _EditSquare!!
    }

@Suppress("ObjectPropertyName")
private var _EditSquare: ImageVector? = null
