package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Subscriptions: ImageVector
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
                moveTo(430f, 733f)
                lineTo(609f, 612f)
                quadTo(616f, 607f, 616f, 600f)
                quadTo(616f, 593f, 609f, 588f)
                lineTo(430f, 468f)
                quadTo(422f, 463f, 414.5f, 467.07f)
                quadTo(407f, 471.13f, 407f, 480f)
                lineTo(407f, 721f)
                quadTo(407f, 729.87f, 414.5f, 733.93f)
                quadTo(422f, 738f, 430f, 733f)
                close()
                moveTo(179f, 260f)
                quadTo(166.25f, 260f, 157.63f, 251.32f)
                quadTo(149f, 242.65f, 149f, 229.82f)
                quadTo(149f, 217f, 157.63f, 208.5f)
                quadTo(166.25f, 200f, 179f, 200f)
                lineTo(781f, 200f)
                quadTo(793.75f, 200f, 802.38f, 208.68f)
                quadTo(811f, 217.35f, 811f, 230.18f)
                quadTo(811f, 243f, 802.38f, 251.5f)
                quadTo(793.75f, 260f, 781f, 260f)
                lineTo(179f, 260f)
                close()
                moveTo(310f, 140f)
                quadTo(297.25f, 140f, 288.63f, 131.32f)
                quadTo(280f, 122.65f, 280f, 109.82f)
                quadTo(280f, 97f, 288.63f, 88.5f)
                quadTo(297.25f, 80f, 310f, 80f)
                lineTo(650f, 80f)
                quadTo(662.75f, 80f, 671.38f, 88.68f)
                quadTo(680f, 97.35f, 680f, 110.18f)
                quadTo(680f, 123f, 671.38f, 131.5f)
                quadTo(662.75f, 140f, 650f, 140f)
                lineTo(310f, 140f)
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
