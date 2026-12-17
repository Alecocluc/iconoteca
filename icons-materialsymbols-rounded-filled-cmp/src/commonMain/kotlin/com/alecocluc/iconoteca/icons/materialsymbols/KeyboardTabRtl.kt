package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardTabRtl: ImageVector
    get() {
        if (_KeyboardTabRtl != null) {
            return _KeyboardTabRtl!!
        }
        _KeyboardTabRtl = ImageVector.Builder(
            name = "KeyboardTabRtl",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 720f)
                quadTo(97f, 720f, 88.5f, 711.5f)
                quadTo(80f, 703f, 80f, 690f)
                lineTo(80f, 270f)
                quadTo(80f, 257f, 88.5f, 248.5f)
                quadTo(97f, 240f, 110f, 240f)
                quadTo(123f, 240f, 131.5f, 248.5f)
                quadTo(140f, 257f, 140f, 270f)
                lineTo(140f, 690f)
                quadTo(140f, 703f, 131.5f, 711.5f)
                quadTo(123f, 720f, 110f, 720f)
                close()
                moveTo(354f, 510f)
                lineTo(501f, 657f)
                quadTo(510f, 666f, 510f, 678.5f)
                quadTo(510f, 691f, 501f, 700f)
                quadTo(492f, 709f, 480f, 709f)
                quadTo(468f, 709f, 459f, 700f)
                lineTo(260f, 501f)
                quadTo(255f, 496f, 253f, 491f)
                quadTo(251f, 486f, 251f, 480f)
                quadTo(251f, 474f, 253f, 469f)
                quadTo(255f, 464f, 260f, 459f)
                lineTo(459f, 260f)
                quadTo(468f, 251f, 480f, 251f)
                quadTo(492f, 251f, 501f, 260f)
                quadTo(510f, 269f, 510f, 281f)
                quadTo(510f, 293f, 501f, 302f)
                lineTo(354f, 450f)
                lineTo(850f, 450f)
                quadTo(863f, 450f, 871.5f, 458.5f)
                quadTo(880f, 467f, 880f, 480f)
                quadTo(880f, 493f, 871.5f, 501.5f)
                quadTo(863f, 510f, 850f, 510f)
                lineTo(354f, 510f)
                close()
            }
        }.build()
        return _KeyboardTabRtl!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardTabRtl: ImageVector? = null
