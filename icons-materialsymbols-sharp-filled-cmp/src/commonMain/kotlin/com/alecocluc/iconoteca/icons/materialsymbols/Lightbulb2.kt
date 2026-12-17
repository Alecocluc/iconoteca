package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Lightbulb2: ImageVector
    get() {
        if (_Lightbulb2 != null) {
            return _Lightbulb2!!
        }
        _Lightbulb2 = ImageVector.Builder(
            name = "Lightbulb2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(325f, 720f)
                lineTo(325f, 593f)
                quadTo(265.63f, 552.98f, 232.81f, 490.39f)
                quadTo(200f, 427.8f, 200f, 357f)
                quadTo(200f, 241.25f, 282f, 160.63f)
                quadTo(364f, 80f, 480.5f, 80f)
                quadTo(597f, 80f, 678.5f, 161.5f)
                quadTo(760f, 243f, 760f, 360f)
                quadTo(760f, 431f, 727f, 492.5f)
                quadTo(694f, 554f, 635f, 593.06f)
                lineTo(635f, 720f)
                lineTo(325f, 720f)
                close()
                moveTo(367f, 880f)
                lineTo(367f, 820f)
                lineTo(594f, 820f)
                lineTo(594f, 880f)
                lineTo(367f, 880f)
                close()
            }
        }.build()
        return _Lightbulb2!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb2: ImageVector? = null
