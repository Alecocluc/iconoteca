package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Timer5Shutter: ImageVector
    get() {
        if (_Timer5Shutter != null) {
            return _Timer5Shutter!!
        }
        _Timer5Shutter = ImageVector.Builder(
            name = "Timer5Shutter",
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
                lineTo(330f, 520f)
                lineTo(330f, 200f)
                lineTo(671f, 200f)
                lineTo(671f, 280f)
                lineTo(410f, 280f)
                lineTo(410f, 440f)
                lineTo(671f, 440f)
                lineTo(671f, 760f)
                lineTo(330f, 760f)
                close()
            }
        }.build()
        return _Timer5Shutter!!
    }

@Suppress("ObjectPropertyName")
private var _Timer5Shutter: ImageVector? = null
