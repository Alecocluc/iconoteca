package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatAlignCenter: ImageVector
    get() {
        if (_FormatAlignCenter != null) {
            return _FormatAlignCenter!!
        }
        _FormatAlignCenter = ImageVector.Builder(
            name = "FormatAlignCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(280f, 675f)
                lineTo(280f, 615f)
                lineTo(680f, 615f)
                lineTo(680f, 675f)
                lineTo(280f, 675f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(280f, 345f)
                lineTo(280f, 285f)
                lineTo(680f, 285f)
                lineTo(680f, 345f)
                lineTo(280f, 345f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
            }
        }.build()
        return _FormatAlignCenter!!
    }

@Suppress("ObjectPropertyName")
private var _FormatAlignCenter: ImageVector? = null
