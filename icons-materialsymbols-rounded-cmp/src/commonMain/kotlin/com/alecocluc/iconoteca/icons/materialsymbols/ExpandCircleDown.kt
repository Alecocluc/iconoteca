package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ExpandCircleDown: ImageVector
    get() {
        if (_ExpandCircleDown != null) {
            return _ExpandCircleDown!!
        }
        _ExpandCircleDown = ImageVector.Builder(
            name = "ExpandCircleDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 524f)
                lineTo(371f, 415f)
                quadTo(362f, 406f, 350f, 406f)
                quadTo(338f, 406f, 329f, 415f)
                quadTo(320f, 424f, 320f, 436.5f)
                quadTo(320f, 449f, 329f, 458f)
                lineTo(459f, 588f)
                quadTo(468f, 597f, 480f, 597f)
                quadTo(492f, 597f, 501f, 588f)
                lineTo(632f, 457f)
                quadTo(641f, 448f, 640.5f, 436f)
                quadTo(640f, 424f, 631f, 415f)
                quadTo(622f, 406f, 610f, 406f)
                quadTo(598f, 406f, 589f, 415f)
                lineTo(480f, 524f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ExpandCircleDown!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandCircleDown: ImageVector? = null
