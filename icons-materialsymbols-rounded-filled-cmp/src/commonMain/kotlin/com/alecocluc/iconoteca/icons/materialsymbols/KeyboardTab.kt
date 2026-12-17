package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardTab: ImageVector
    get() {
        if (_KeyboardTab != null) {
            return _KeyboardTab!!
        }
        _KeyboardTab = ImageVector.Builder(
            name = "KeyboardTab",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(828.5f, 711.5f)
                quadTo(820f, 703f, 820f, 690f)
                lineTo(820f, 270f)
                quadTo(820f, 257f, 828.5f, 248.5f)
                quadTo(837f, 240f, 850f, 240f)
                quadTo(863f, 240f, 871.5f, 248.5f)
                quadTo(880f, 257f, 880f, 270f)
                lineTo(880f, 690f)
                quadTo(880f, 703f, 871.5f, 711.5f)
                quadTo(863f, 720f, 850f, 720f)
                quadTo(837f, 720f, 828.5f, 711.5f)
                close()
                moveTo(606f, 510f)
                lineTo(110f, 510f)
                quadTo(97f, 510f, 88.5f, 501.5f)
                quadTo(80f, 493f, 80f, 480f)
                quadTo(80f, 467f, 88.5f, 458.5f)
                quadTo(97f, 450f, 110f, 450f)
                lineTo(606f, 450f)
                lineTo(459f, 302f)
                quadTo(450f, 293f, 450f, 281f)
                quadTo(450f, 269f, 459f, 260f)
                quadTo(468f, 251f, 480f, 251f)
                quadTo(492f, 251f, 501f, 260f)
                lineTo(700f, 459f)
                quadTo(705f, 464f, 707f, 469f)
                quadTo(709f, 474f, 709f, 480f)
                quadTo(709f, 486f, 707f, 491f)
                quadTo(705f, 496f, 700f, 501f)
                lineTo(501f, 700f)
                quadTo(492f, 709f, 480f, 709f)
                quadTo(468f, 709f, 459f, 700f)
                quadTo(450f, 691f, 450f, 678.5f)
                quadTo(450f, 666f, 459f, 657f)
                lineTo(606f, 510f)
                close()
            }
        }.build()
        return _KeyboardTab!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardTab: ImageVector? = null
