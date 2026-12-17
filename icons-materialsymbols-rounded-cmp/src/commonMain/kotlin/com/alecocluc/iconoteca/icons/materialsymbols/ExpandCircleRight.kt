package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ExpandCircleRight: ImageVector
    get() {
        if (_ExpandCircleRight != null) {
            return _ExpandCircleRight!!
        }
        _ExpandCircleRight = ImageVector.Builder(
            name = "ExpandCircleRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(524f, 480f)
                lineTo(415f, 589f)
                quadTo(406f, 598f, 406f, 610f)
                quadTo(406f, 622f, 415f, 631f)
                quadTo(424f, 640f, 436.5f, 640f)
                quadTo(449f, 640f, 458f, 631f)
                lineTo(588f, 501f)
                quadTo(597f, 492f, 597f, 480f)
                quadTo(597f, 468f, 588f, 459f)
                lineTo(457f, 328f)
                quadTo(448f, 319f, 436f, 319.5f)
                quadTo(424f, 320f, 415f, 329f)
                quadTo(406f, 338f, 406f, 350f)
                quadTo(406f, 362f, 415f, 371f)
                lineTo(524f, 480f)
                close()
                moveTo(480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 635.5f, 111.5f)
                quadTo(708f, 143f, 762.5f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 762.5f, 762.5f)
                quadTo(708f, 817f, 635.5f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(621f, 820f, 720.5f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 720.5f, 239f)
                quadTo(621f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239f, 720.5f)
                quadTo(338f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ExpandCircleRight!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandCircleRight: ImageVector? = null
