package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatIndentDecrease: ImageVector
    get() {
        if (_FormatIndentDecrease != null) {
            return _FormatIndentDecrease!!
        }
        _FormatIndentDecrease = ImageVector.Builder(
            name = "FormatIndentDecrease",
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
                moveTo(440f, 675f)
                lineTo(440f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 675f)
                lineTo(440f, 675f)
                close()
                moveTo(440f, 510f)
                lineTo(440f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(440f, 510f)
                close()
                moveTo(440f, 345f)
                lineTo(440f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 345f)
                lineTo(440f, 345f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(261f, 617f)
                lineTo(120f, 477f)
                lineTo(261f, 341f)
                lineTo(261f, 617f)
                close()
            }
        }.build()
        return _FormatIndentDecrease!!
    }

@Suppress("ObjectPropertyName")
private var _FormatIndentDecrease: ImageVector? = null
