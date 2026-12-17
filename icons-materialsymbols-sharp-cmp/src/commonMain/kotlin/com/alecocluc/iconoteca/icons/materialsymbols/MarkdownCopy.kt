package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MarkdownCopy: ImageVector
    get() {
        if (_MarkdownCopy != null) {
            return _MarkdownCopy!!
        }
        _MarkdownCopy = ImageVector.Builder(
            name = "MarkdownCopy",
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
                moveTo(389f, 540f)
                lineTo(439f, 540f)
                lineTo(439f, 350f)
                lineTo(496f, 350f)
                lineTo(496f, 477f)
                lineTo(546f, 477f)
                lineTo(546f, 350f)
                lineTo(602f, 350f)
                lineTo(602f, 540f)
                lineTo(652f, 540f)
                lineTo(652f, 300f)
                lineTo(389f, 300f)
                lineTo(389f, 540f)
                close()
                moveTo(300f, 700f)
                lineTo(300f, 140f)
                lineTo(300f, 700f)
                close()
            }
        }.build()
        return _MarkdownCopy!!
    }

@Suppress("ObjectPropertyName")
private var _MarkdownCopy: ImageVector? = null
