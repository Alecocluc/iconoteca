package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Docs: ImageVector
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
                moveTo(260f, 880f)
                quadTo(236f, 880f, 218f, 862f)
                quadTo(200f, 844f, 200f, 820f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(534f, 80f)
                quadTo(546.29f, 80f, 557.42f, 84.43f)
                quadTo(568.55f, 88.87f, 577f, 97f)
                lineTo(742f, 261f)
                quadTo(750f, 269f, 755f, 280.28f)
                quadTo(760f, 291.56f, 760f, 304f)
                lineTo(760f, 820f)
                quadTo(760f, 844f, 742f, 862f)
                quadTo(724f, 880f, 700f, 880f)
                lineTo(260f, 880f)
                close()
                moveTo(450f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 820f)
                lineTo(700f, 820f)
                lineTo(700f, 387f)
                lineTo(563f, 387f)
                quadTo(515.92f, 387f, 482.96f, 354.04f)
                quadTo(450f, 321.08f, 450f, 274f)
                lineTo(450f, 140f)
                close()
                moveTo(510f, 140f)
                lineTo(510f, 274f)
                quadTo(510f, 296.53f, 525.24f, 311.76f)
                quadTo(540.47f, 327f, 563f, 327f)
                lineTo(700f, 327f)
                lineTo(700f, 304f)
                lineTo(534f, 140f)
                lineTo(510f, 140f)
                close()
                moveTo(380f, 732f)
                quadTo(367.25f, 732f, 358.63f, 723.32f)
                quadTo(350f, 714.65f, 350f, 701.82f)
                quadTo(350f, 689f, 358.63f, 680.5f)
                quadTo(367.25f, 672f, 380f, 672f)
                lineTo(497f, 672f)
                quadTo(509.75f, 672f, 518.38f, 680.68f)
                quadTo(527f, 689.35f, 527f, 702.18f)
                quadTo(527f, 715f, 518.38f, 723.5f)
                quadTo(509.75f, 732f, 497f, 732f)
                lineTo(380f, 732f)
                close()
                moveTo(380f, 592f)
                quadTo(367.25f, 592f, 358.63f, 583.32f)
                quadTo(350f, 574.65f, 350f, 561.82f)
                quadTo(350f, 549f, 358.63f, 540.5f)
                quadTo(367.25f, 532f, 380f, 532f)
                lineTo(580f, 532f)
                quadTo(592.75f, 532f, 601.38f, 540.68f)
                quadTo(610f, 549.35f, 610f, 562.18f)
                quadTo(610f, 575f, 601.38f, 583.5f)
                quadTo(592.75f, 592f, 580f, 592f)
                lineTo(380f, 592f)
                close()
            }
        }.build()
        return _Docs!!
    }

@Suppress("ObjectPropertyName")
private var _Docs: ImageVector? = null
