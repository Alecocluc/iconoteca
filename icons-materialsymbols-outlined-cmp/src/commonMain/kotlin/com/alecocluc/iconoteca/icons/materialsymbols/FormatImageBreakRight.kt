package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatImageBreakRight: ImageVector
    get() {
        if (_FormatImageBreakRight != null) {
            return _FormatImageBreakRight!!
        }
        _FormatImageBreakRight = ImageVector.Builder(
            name = "FormatImageBreakRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(450f, 675f)
                lineTo(450f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 675f)
                lineTo(450f, 675f)
                close()
                moveTo(510f, 615f)
                lineTo(780f, 615f)
                lineTo(780f, 345f)
                lineTo(510f, 345f)
                lineTo(510f, 615f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(645f, 480f)
                close()
            }
        }.build()
        return _FormatImageBreakRight!!
    }

@Suppress("ObjectPropertyName")
private var _FormatImageBreakRight: ImageVector? = null
