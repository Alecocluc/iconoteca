package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Altitude: ImageVector
    get() {
        if (_Altitude != null) {
            return _Altitude!!
        }
        _Altitude = ImageVector.Builder(
            name = "Altitude",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 470f)
                lineTo(730f, 289f)
                lineTo(656f, 362f)
                lineTo(614f, 320f)
                lineTo(760f, 174f)
                lineTo(906f, 320f)
                lineTo(864f, 363f)
                lineTo(790f, 289f)
                lineTo(790f, 470f)
                lineTo(730f, 470f)
                close()
                moveTo(40f, 880f)
                lineTo(280f, 560f)
                lineTo(475f, 820f)
                lineTo(800f, 820f)
                lineTo(560f, 501f)
                lineTo(435f, 667f)
                lineTo(397f, 617f)
                lineTo(560f, 400f)
                lineTo(920f, 880f)
                lineTo(40f, 880f)
                close()
                moveTo(435f, 820f)
                close()
            }
        }.build()
        return _Altitude!!
    }

@Suppress("ObjectPropertyName")
private var _Altitude: ImageVector? = null
