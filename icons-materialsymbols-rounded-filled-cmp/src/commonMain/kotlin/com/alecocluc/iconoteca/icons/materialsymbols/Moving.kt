package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Moving: ImageVector
    get() {
        if (_Moving != null) {
            return _Moving!!
        }
        _Moving = ImageVector.Builder(
            name = "Moving",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 343f)
                lineTo(614f, 548f)
                quadTo(582f, 580f, 536f, 580f)
                quadTo(490f, 580f, 458f, 548f)
                lineTo(411f, 501f)
                quadTo(397f, 487f, 376f, 487f)
                quadTo(355f, 487f, 341f, 501f)
                lineTo(143f, 699f)
                quadTo(134f, 708f, 122f, 708f)
                quadTo(110f, 708f, 101f, 699f)
                quadTo(92f, 690f, 92f, 678f)
                quadTo(92f, 666f, 101f, 657f)
                lineTo(299f, 459f)
                quadTo(331f, 427f, 377f, 427f)
                quadTo(423f, 427f, 455f, 459f)
                lineTo(501f, 505f)
                quadTo(516f, 520f, 536.5f, 520f)
                quadTo(557f, 520f, 572f, 505f)
                lineTo(777f, 300f)
                lineTo(690f, 300f)
                quadTo(677f, 300f, 668.5f, 291.5f)
                quadTo(660f, 283f, 660f, 270f)
                quadTo(660f, 257f, 668.5f, 248.5f)
                quadTo(677f, 240f, 690f, 240f)
                lineTo(850f, 240f)
                quadTo(863f, 240f, 871.5f, 248.5f)
                quadTo(880f, 257f, 880f, 270f)
                lineTo(880f, 430f)
                quadTo(880f, 443f, 871.5f, 451.5f)
                quadTo(863f, 460f, 850f, 460f)
                quadTo(837f, 460f, 828.5f, 451.5f)
                quadTo(820f, 443f, 820f, 430f)
                lineTo(820f, 343f)
                close()
            }
        }.build()
        return _Moving!!
    }

@Suppress("ObjectPropertyName")
private var _Moving: ImageVector? = null
