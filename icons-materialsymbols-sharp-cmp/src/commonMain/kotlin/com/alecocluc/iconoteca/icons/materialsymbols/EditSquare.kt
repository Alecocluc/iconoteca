package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EditSquare: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(585f, 120f)
                lineTo(525f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 432f)
                lineTo(840f, 372f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(360f, 600f)
                lineTo(360f, 430f)
                lineTo(784f, 6f)
                lineTo(952f, 176f)
                lineTo(530f, 600f)
                lineTo(360f, 600f)
                close()
                moveTo(868f, 175f)
                lineTo(784f, 91f)
                lineTo(868f, 175f)
                close()
                moveTo(420f, 540f)
                lineTo(505f, 540f)
                lineTo(758f, 287f)
                lineTo(715f, 245f)
                lineTo(672f, 203f)
                lineTo(420f, 454f)
                lineTo(420f, 540f)
                close()
                moveTo(715f, 245f)
                lineTo(672f, 203f)
                lineTo(715f, 245f)
                lineTo(758f, 287f)
                lineTo(715f, 245f)
                close()
            }
        }.build()
        return _EditSquare!!
    }

@Suppress("ObjectPropertyName")
private var _EditSquare: ImageVector? = null
