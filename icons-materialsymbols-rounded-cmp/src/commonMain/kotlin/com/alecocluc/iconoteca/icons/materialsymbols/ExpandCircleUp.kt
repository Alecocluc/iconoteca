package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ExpandCircleUp: ImageVector
    get() {
        if (_ExpandCircleUp != null) {
            return _ExpandCircleUp!!
        }
        _ExpandCircleUp = ImageVector.Builder(
            name = "ExpandCircleUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 436f)
                lineTo(589f, 545f)
                quadTo(598f, 554f, 610f, 554f)
                quadTo(622f, 554f, 631f, 545f)
                quadTo(640f, 536f, 640f, 523.5f)
                quadTo(640f, 511f, 631f, 502f)
                lineTo(501f, 372f)
                quadTo(492f, 363f, 480f, 363f)
                quadTo(468f, 363f, 459f, 372f)
                lineTo(328f, 503f)
                quadTo(319f, 512f, 319.5f, 524f)
                quadTo(320f, 536f, 329f, 545f)
                quadTo(338f, 554f, 350f, 554f)
                quadTo(362f, 554f, 371f, 545f)
                lineTo(480f, 436f)
                close()
                moveTo(480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324.5f)
                quadTo(143f, 252f, 197f, 197.5f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 635.5f, 111.5f)
                quadTo(708f, 143f, 762.5f, 197.5f)
                quadTo(817f, 252f, 848.5f, 324.5f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 762.5f, 763f)
                quadTo(708f, 817f, 635.5f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(621f, 820f, 720.5f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 339f, 720.5f, 239.5f)
                quadTo(621f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239.5f)
                quadTo(140f, 339f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ExpandCircleUp!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandCircleUp: ImageVector? = null
