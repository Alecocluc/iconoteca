package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TvNext: ImageVector
    get() {
        if (_TvNext != null) {
            return _TvNext!!
        }
        _TvNext = ImageVector.Builder(
            name = "TvNext",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(868f, 730f)
                lineTo(768f, 630f)
                quadTo(758f, 620.04f, 758f, 607.02f)
                quadTo(758f, 594f, 767.97f, 584f)
                quadTo(777.93f, 574f, 790.97f, 574f)
                quadTo(804f, 574f, 814f, 584f)
                lineTo(940f, 709f)
                quadTo(949f, 718f, 949f, 730f)
                quadTo(949f, 742f, 940f, 751f)
                lineTo(814f, 877f)
                quadTo(804.04f, 887f, 791.02f, 887f)
                quadTo(778f, 887f, 768f, 876.82f)
                quadTo(758f, 866.63f, 758f, 853.32f)
                quadTo(758f, 840f, 768f, 830f)
                lineTo(868f, 730f)
                close()
                moveTo(360f, 840f)
                quadTo(347.25f, 840f, 338.63f, 831.37f)
                quadTo(330f, 822.75f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 447f)
                quadTo(880f, 459.75f, 871.32f, 468.37f)
                quadTo(862.65f, 477f, 849.82f, 477f)
                quadTo(837f, 477f, 828.5f, 468.37f)
                quadTo(820f, 459.75f, 820f, 447f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(656f, 700f)
                quadTo(668.75f, 700f, 677.38f, 708.68f)
                quadTo(686f, 717.35f, 686f, 730.18f)
                quadTo(686f, 743f, 677.38f, 751.5f)
                quadTo(668.75f, 760f, 656f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 822.75f, 621.38f, 831.37f)
                quadTo(612.75f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _TvNext!!
    }

@Suppress("ObjectPropertyName")
private var _TvNext: ImageVector? = null
