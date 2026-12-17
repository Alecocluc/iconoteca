package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SelectCheckBox: ImageVector
    get() {
        if (_SelectCheckBox != null) {
            return _SelectCheckBox!!
        }
        _SelectCheckBox = ImageVector.Builder(
            name = "SelectCheckBox",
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
                lineTo(844f, 120f)
                lineTo(784f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 437f)
                lineTo(840f, 377f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(461f, 672f)
                lineTo(239f, 450f)
                lineTo(281f, 408f)
                lineTo(461f, 588f)
                lineTo(843f, 206f)
                lineTo(885f, 248f)
                lineTo(461f, 672f)
                close()
            }
        }.build()
        return _SelectCheckBox!!
    }

@Suppress("ObjectPropertyName")
private var _SelectCheckBox: ImageVector? = null
