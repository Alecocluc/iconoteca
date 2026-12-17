package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Timer3: ImageVector
    get() {
        if (_Timer3 != null) {
            return _Timer3!!
        }
        _Timer3 = ImageVector.Builder(
            name = "Timer3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 760f)
                lineTo(330f, 680f)
                lineTo(591f, 680f)
                lineTo(591f, 520f)
                lineTo(372f, 520f)
                lineTo(372f, 440f)
                lineTo(591f, 440f)
                lineTo(591f, 280f)
                lineTo(330f, 280f)
                lineTo(330f, 200f)
                lineTo(671f, 200f)
                lineTo(671f, 440f)
                lineTo(631f, 482f)
                lineTo(671f, 520f)
                lineTo(671f, 760f)
                lineTo(330f, 760f)
                close()
            }
        }.build()
        return _Timer3!!
    }

@Suppress("ObjectPropertyName")
private var _Timer3: ImageVector? = null
