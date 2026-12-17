package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatUnderlined: ImageVector
    get() {
        if (_FormatUnderlined != null) {
            return _FormatUnderlined!!
        }
        _FormatUnderlined = ImageVector.Builder(
            name = "FormatUnderlined",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 820f)
                quadTo(217f, 820f, 208.5f, 811.5f)
                quadTo(200f, 803f, 200f, 790f)
                quadTo(200f, 777f, 208.5f, 768.5f)
                quadTo(217f, 760f, 230f, 760f)
                lineTo(730f, 760f)
                quadTo(743f, 760f, 751.5f, 768.5f)
                quadTo(760f, 777f, 760f, 790f)
                quadTo(760f, 803f, 751.5f, 811.5f)
                quadTo(743f, 820f, 730f, 820f)
                lineTo(230f, 820f)
                close()
                moveTo(323.5f, 621.5f)
                quadTo(267f, 563f, 267f, 463f)
                lineTo(267f, 161f)
                quadTo(267f, 144f, 279.5f, 132f)
                quadTo(292f, 120f, 309f, 120f)
                quadTo(326f, 120f, 338f, 132f)
                quadTo(350f, 144f, 350f, 161f)
                lineTo(350f, 463f)
                quadTo(350f, 526f, 384f, 564f)
                quadTo(418f, 602f, 480f, 602f)
                quadTo(542f, 602f, 576f, 564f)
                quadTo(610f, 526f, 610f, 463f)
                lineTo(610f, 161f)
                quadTo(610f, 144f, 622.5f, 132f)
                quadTo(635f, 120f, 652f, 120f)
                quadTo(669f, 120f, 681f, 132f)
                quadTo(693f, 144f, 693f, 161f)
                lineTo(693f, 463f)
                quadTo(693f, 563f, 636.5f, 621.5f)
                quadTo(580f, 680f, 480f, 680f)
                quadTo(380f, 680f, 323.5f, 621.5f)
                close()
            }
        }.build()
        return _FormatUnderlined!!
    }

@Suppress("ObjectPropertyName")
private var _FormatUnderlined: ImageVector? = null
