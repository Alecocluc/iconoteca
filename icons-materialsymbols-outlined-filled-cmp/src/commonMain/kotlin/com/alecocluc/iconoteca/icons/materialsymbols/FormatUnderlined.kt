package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatUnderlined: ImageVector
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
                moveTo(200f, 820f)
                lineTo(200f, 760f)
                lineTo(760f, 760f)
                lineTo(760f, 820f)
                lineTo(200f, 820f)
                close()
                moveTo(323.5f, 621.5f)
                quadTo(267f, 563f, 267f, 463f)
                lineTo(267f, 120f)
                lineTo(350f, 120f)
                lineTo(350f, 463f)
                quadTo(350f, 526f, 384f, 564f)
                quadTo(418f, 602f, 480f, 602f)
                quadTo(542f, 602f, 576f, 564f)
                quadTo(610f, 526f, 610f, 463f)
                lineTo(610f, 120f)
                lineTo(693f, 120f)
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
