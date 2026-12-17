package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Docs: ImageVector
    get() {
        if (_Docs != null) {
            return _Docs!!
        }
        _Docs = ImageVector.Builder(
            name = "Docs",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(499f, 80f)
                lineTo(499f, 226f)
                quadTo(499f, 273.08f, 531.96f, 306.04f)
                quadTo(564.92f, 339f, 612f, 339f)
                lineTo(760f, 339f)
                lineTo(760f, 820f)
                quadTo(760f, 844f, 742f, 862f)
                quadTo(724f, 880f, 700f, 880f)
                lineTo(260f, 880f)
                quadTo(236f, 880f, 218f, 862f)
                quadTo(200f, 844f, 200f, 820f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(499f, 80f)
                close()
                moveTo(559f, 80f)
                lineTo(760f, 279f)
                lineTo(612f, 279f)
                quadTo(589.47f, 279f, 574.24f, 263.76f)
                quadTo(559f, 248.53f, 559f, 226f)
                lineTo(559f, 80f)
                close()
                moveTo(380f, 732f)
                lineTo(497f, 732f)
                quadTo(509.75f, 732f, 518.38f, 723.32f)
                quadTo(527f, 714.65f, 527f, 701.82f)
                quadTo(527f, 689f, 518.38f, 680.5f)
                quadTo(509.75f, 672f, 497f, 672f)
                lineTo(380f, 672f)
                quadTo(367.25f, 672f, 358.63f, 680.68f)
                quadTo(350f, 689.35f, 350f, 702.18f)
                quadTo(350f, 715f, 358.63f, 723.5f)
                quadTo(367.25f, 732f, 380f, 732f)
                close()
                moveTo(380f, 592f)
                lineTo(580f, 592f)
                quadTo(592.75f, 592f, 601.38f, 583.32f)
                quadTo(610f, 574.65f, 610f, 561.82f)
                quadTo(610f, 549f, 601.38f, 540.5f)
                quadTo(592.75f, 532f, 580f, 532f)
                lineTo(380f, 532f)
                quadTo(367.25f, 532f, 358.63f, 540.68f)
                quadTo(350f, 549.35f, 350f, 562.18f)
                quadTo(350f, 575f, 358.63f, 583.5f)
                quadTo(367.25f, 592f, 380f, 592f)
                close()
            }
        }.build()
        return _Docs!!
    }

@Suppress("ObjectPropertyName")
private var _Docs: ImageVector? = null
