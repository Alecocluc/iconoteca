package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Drafts: ImageVector
    get() {
        if (_Drafts != null) {
            return _Drafts!!
        }
        _Drafts = ImageVector.Builder(
            name = "Drafts",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(511f, 58f)
                lineTo(851f, 262f)
                quadTo(868f, 271f, 874f, 286.5f)
                quadTo(880f, 302f, 880f, 317f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 317f)
                quadTo(80f, 302f, 86.5f, 286.5f)
                quadTo(93f, 271f, 109f, 262f)
                lineTo(449f, 58f)
                quadTo(463.48f, 50f, 480.24f, 50f)
                quadTo(497f, 50f, 511f, 58f)
                close()
                moveTo(480f, 506f)
                lineTo(816f, 309f)
                lineTo(480f, 107f)
                lineTo(144f, 309f)
                lineTo(480f, 506f)
                close()
                moveTo(450f, 555f)
                lineTo(140f, 373f)
                lineTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 373f)
                lineTo(510f, 555f)
                quadTo(496.13f, 563f, 480.06f, 563f)
                quadTo(464f, 563f, 450f, 555f)
                close()
                moveTo(510f, 780f)
                lineTo(820f, 780f)
                lineTo(140f, 780f)
                lineTo(510f, 780f)
                close()
            }
        }.build()
        return _Drafts!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts: ImageVector? = null
