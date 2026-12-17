package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SelectCheckBox: ImageVector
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
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(794f, 120f, 805.5f, 126f)
                quadTo(817f, 132f, 824f, 140f)
                lineTo(780f, 184f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 437f)
                lineTo(840f, 377f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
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
