package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VerticalAlignCenter: ImageVector
    get() {
        if (_VerticalAlignCenter != null) {
            return _VerticalAlignCenter!!
        }
        _VerticalAlignCenter = ImageVector.Builder(
            name = "VerticalAlignCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 678f)
                lineTo(364f, 764f)
                lineTo(320f, 720f)
                lineTo(480f, 560f)
                lineTo(640f, 720f)
                lineTo(596f, 764f)
                lineTo(510f, 678f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(160f, 510f)
                lineTo(160f, 450f)
                lineTo(800f, 450f)
                lineTo(800f, 510f)
                lineTo(160f, 510f)
                close()
                moveTo(480f, 400f)
                lineTo(320f, 240f)
                lineTo(364f, 196f)
                lineTo(450f, 282f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 282f)
                lineTo(596f, 196f)
                lineTo(640f, 240f)
                lineTo(480f, 400f)
                close()
            }
        }.build()
        return _VerticalAlignCenter!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalAlignCenter: ImageVector? = null
