package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Subscriptions: ImageVector
    get() {
        if (_Subscriptions != null) {
            return _Subscriptions!!
        }
        _Subscriptions = ImageVector.Builder(
            name = "Subscriptions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 380f)
                quadTo(80f, 356f, 98f, 338f)
                quadTo(116f, 320f, 140f, 320f)
                lineTo(820f, 320f)
                quadTo(844f, 320f, 862f, 338f)
                quadTo(880f, 356f, 880f, 380f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 380f)
                lineTo(140f, 380f)
                lineTo(140f, 820f)
                close()
                moveTo(407f, 749f)
                lineTo(628f, 600f)
                lineTo(407f, 452f)
                lineTo(407f, 749f)
                close()
                moveTo(149f, 260f)
                lineTo(149f, 200f)
                lineTo(811f, 200f)
                lineTo(811f, 260f)
                lineTo(149f, 260f)
                close()
                moveTo(280f, 140f)
                lineTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 140f)
                lineTo(280f, 140f)
                close()
                moveTo(140f, 820f)
                lineTo(140f, 380f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _Subscriptions!!
    }

@Suppress("ObjectPropertyName")
private var _Subscriptions: ImageVector? = null
