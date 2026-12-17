package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Strategy: ImageVector
    get() {
        if (_Strategy != null) {
            return _Strategy!!
        }
        _Strategy = ImageVector.Builder(
            name = "Strategy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 880f)
                lineTo(320f, 740f)
                lineTo(320f, 460f)
                lineTo(470f, 372f)
                lineTo(470f, 600f)
                lineTo(650f, 600f)
                lineTo(650f, 372f)
                lineTo(800f, 460f)
                lineTo(800f, 740f)
                lineTo(560f, 880f)
                close()
                moveTo(220f, 440f)
                lineTo(80f, 360f)
                lineTo(80f, 200f)
                lineTo(220f, 120f)
                lineTo(360f, 200f)
                lineTo(360f, 360f)
                lineTo(220f, 440f)
                close()
                moveTo(530f, 540f)
                lineTo(530f, 80f)
                lineTo(881f, 80f)
                lineTo(808f, 190f)
                lineTo(881f, 300f)
                lineTo(590f, 300f)
                lineTo(590f, 540f)
                lineTo(530f, 540f)
                close()
            }
        }.build()
        return _Strategy!!
    }

@Suppress("ObjectPropertyName")
private var _Strategy: ImageVector? = null
