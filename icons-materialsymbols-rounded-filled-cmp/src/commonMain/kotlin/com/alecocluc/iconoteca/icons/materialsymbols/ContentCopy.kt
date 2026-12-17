package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ContentCopy: ImageVector
    get() {
        if (_ContentCopy != null) {
            return _ContentCopy!!
        }
        _ContentCopy = ImageVector.Builder(
            name = "ContentCopy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 760f)
                quadTo(276f, 760f, 258f, 742f)
                quadTo(240f, 724f, 240f, 700f)
                lineTo(240f, 140f)
                quadTo(240f, 116f, 258f, 98f)
                quadTo(276f, 80f, 300f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 700f)
                quadTo(800f, 724f, 782f, 742f)
                quadTo(764f, 760f, 740f, 760f)
                lineTo(300f, 760f)
                close()
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 230f)
                quadTo(120f, 217f, 128.5f, 208.5f)
                quadTo(137f, 200f, 150f, 200f)
                quadTo(163f, 200f, 171.5f, 208.5f)
                quadTo(180f, 217f, 180f, 230f)
                lineTo(180f, 820f)
                lineTo(650f, 820f)
                quadTo(663f, 820f, 671.5f, 828.5f)
                quadTo(680f, 837f, 680f, 850f)
                quadTo(680f, 863f, 671.5f, 871.5f)
                quadTo(663f, 880f, 650f, 880f)
                lineTo(180f, 880f)
                close()
            }
        }.build()
        return _ContentCopy!!
    }

@Suppress("ObjectPropertyName")
private var _ContentCopy: ImageVector? = null
