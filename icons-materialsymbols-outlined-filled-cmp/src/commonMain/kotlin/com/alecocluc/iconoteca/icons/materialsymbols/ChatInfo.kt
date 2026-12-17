package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChatInfo: ImageVector
    get() {
        if (_ChatInfo != null) {
            return _ChatInfo!!
        }
        _ChatInfo = ImageVector.Builder(
            name = "ChatInfo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 266f)
                quadTo(494f, 266f, 503.5f, 256.5f)
                quadTo(513f, 247f, 513f, 233f)
                quadTo(513f, 219f, 503.5f, 209.5f)
                quadTo(494f, 200f, 480f, 200f)
                quadTo(466f, 200f, 456.5f, 209.5f)
                quadTo(447f, 219f, 447f, 233f)
                quadTo(447f, 247f, 456.5f, 256.5f)
                quadTo(466f, 266f, 480f, 266f)
                close()
                moveTo(450f, 593f)
                lineTo(510f, 593f)
                lineTo(510f, 342f)
                lineTo(450f, 342f)
                lineTo(450f, 593f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _ChatInfo!!
    }

@Suppress("ObjectPropertyName")
private var _ChatInfo: ImageVector? = null
