package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HorizontalAlignCenter: ImageVector
    get() {
        if (_HorizontalAlignCenter != null) {
            return _HorizontalAlignCenter!!
        }
        _HorizontalAlignCenter = ImageVector.Builder(
            name = "HorizontalAlignCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(720f, 640f)
                lineTo(560f, 480f)
                lineTo(720f, 320f)
                lineTo(764f, 364f)
                lineTo(678f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(678f, 510f)
                lineTo(764f, 596f)
                lineTo(720f, 640f)
                close()
                moveTo(450f, 800f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 800f)
                lineTo(450f, 800f)
                close()
                moveTo(240f, 640f)
                lineTo(196f, 596f)
                lineTo(282f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(282f, 450f)
                lineTo(196f, 364f)
                lineTo(240f, 320f)
                lineTo(400f, 480f)
                lineTo(240f, 640f)
                close()
            }
        }.build()
        return _HorizontalAlignCenter!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalAlignCenter: ImageVector? = null
