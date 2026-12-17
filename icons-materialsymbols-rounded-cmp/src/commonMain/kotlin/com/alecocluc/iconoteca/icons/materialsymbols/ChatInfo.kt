package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChatInfo: ImageVector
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
                moveTo(501.5f, 584.37f)
                quadTo(510f, 575.75f, 510f, 563f)
                lineTo(510f, 372f)
                quadTo(510f, 359.25f, 501.32f, 350.62f)
                quadTo(492.65f, 342f, 479.82f, 342f)
                quadTo(467f, 342f, 458.5f, 350.62f)
                quadTo(450f, 359.25f, 450f, 372f)
                lineTo(450f, 563f)
                quadTo(450f, 575.75f, 458.68f, 584.37f)
                quadTo(467.35f, 593f, 480.18f, 593f)
                quadTo(493f, 593f, 501.5f, 584.37f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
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
