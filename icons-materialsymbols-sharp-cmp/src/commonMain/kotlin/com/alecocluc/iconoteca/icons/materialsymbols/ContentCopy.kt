package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ContentCopy: ImageVector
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
                moveTo(240f, 760f)
                lineTo(240f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 760f)
                lineTo(240f, 760f)
                close()
                moveTo(300f, 700f)
                lineTo(740f, 700f)
                lineTo(740f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 700f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 820f)
                lineTo(680f, 820f)
                lineTo(680f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(300f, 700f)
                lineTo(300f, 140f)
                lineTo(300f, 700f)
                close()
            }
        }.build()
        return _ContentCopy!!
    }

@Suppress("ObjectPropertyName")
private var _ContentCopy: ImageVector? = null
