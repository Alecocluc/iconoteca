package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MarkdownCopy: ImageVector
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
                moveTo(300f, 700f)
                lineTo(740f, 700f)
                lineTo(740f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 700f)
                close()
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 820f)
                lineTo(680f, 820f)
                lineTo(680f, 880f)
                lineTo(180f, 880f)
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
                lineTo(652f, 334f)
                quadTo(652f, 319.55f, 642.51f, 309.78f)
                quadTo(633.03f, 300f, 619f, 300f)
                lineTo(422f, 300f)
                quadTo(407.98f, 300f, 398.49f, 309.78f)
                quadTo(389f, 319.55f, 389f, 334f)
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
