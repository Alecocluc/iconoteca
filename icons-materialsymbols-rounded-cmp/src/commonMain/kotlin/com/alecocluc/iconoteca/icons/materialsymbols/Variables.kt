package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Variables: ImageVector
    get() {
        if (_Variables != null) {
            return _Variables!!
        }
        _Variables = ImageVector.Builder(
            name = "Variables",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 650f)
                lineTo(120f, 310f)
                quadTo(120f, 297.25f, 128.63f, 288.62f)
                quadTo(137.25f, 280f, 150f, 280f)
                lineTo(810f, 280f)
                quadTo(822.75f, 280f, 831.38f, 288.62f)
                quadTo(840f, 297.25f, 840f, 310f)
                lineTo(840f, 650f)
                quadTo(840f, 662.75f, 831.38f, 671.37f)
                quadTo(822.75f, 680f, 810f, 680f)
                lineTo(150f, 680f)
                quadTo(137.25f, 680f, 128.63f, 671.37f)
                quadTo(120f, 662.75f, 120f, 650f)
                close()
                moveTo(180f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                close()
                moveTo(180f, 620f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                close()
            }
        }.build()
        return _Variables!!
    }

@Suppress("ObjectPropertyName")
private var _Variables: ImageVector? = null
