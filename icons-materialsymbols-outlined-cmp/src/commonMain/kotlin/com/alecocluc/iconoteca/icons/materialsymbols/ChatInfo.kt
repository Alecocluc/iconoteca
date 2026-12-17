package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ChatInfo: ImageVector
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
                moveTo(479.98f, 266f)
                quadTo(494f, 266f, 503.5f, 256.52f)
                quadTo(513f, 247.04f, 513f, 233.02f)
                quadTo(513f, 219f, 503.52f, 209.5f)
                quadTo(494.04f, 200f, 480.02f, 200f)
                quadTo(466f, 200f, 456.5f, 209.48f)
                quadTo(447f, 218.96f, 447f, 232.98f)
                quadTo(447f, 247f, 456.48f, 256.5f)
                quadTo(465.96f, 266f, 479.98f, 266f)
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
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _ChatInfo!!
    }

@Suppress("ObjectPropertyName")
private var _ChatInfo: ImageVector? = null
