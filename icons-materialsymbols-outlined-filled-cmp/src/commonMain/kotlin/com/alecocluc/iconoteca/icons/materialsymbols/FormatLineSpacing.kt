package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatLineSpacing: ImageVector
    get() {
        if (_FormatLineSpacing != null) {
            return _FormatLineSpacing!!
        }
        _FormatLineSpacing = ImageVector.Builder(
            name = "FormatLineSpacing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 801f)
                lineTo(80f, 641f)
                lineTo(122f, 599f)
                lineTo(210f, 685f)
                lineTo(210f, 277f)
                lineTo(122f, 363f)
                lineTo(80f, 321f)
                lineTo(240f, 161f)
                lineTo(400f, 321f)
                lineTo(358f, 363f)
                lineTo(270f, 277f)
                lineTo(270f, 685f)
                lineTo(358f, 599f)
                lineTo(400f, 641f)
                lineTo(240f, 801f)
                close()
                moveTo(480f, 760f)
                lineTo(480f, 700f)
                lineTo(880f, 700f)
                lineTo(880f, 760f)
                lineTo(480f, 760f)
                close()
                moveTo(480f, 510f)
                lineTo(480f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(480f, 510f)
                close()
                moveTo(480f, 260f)
                lineTo(480f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 260f)
                lineTo(480f, 260f)
                close()
            }
        }.build()
        return _FormatLineSpacing!!
    }

@Suppress("ObjectPropertyName")
private var _FormatLineSpacing: ImageVector? = null
