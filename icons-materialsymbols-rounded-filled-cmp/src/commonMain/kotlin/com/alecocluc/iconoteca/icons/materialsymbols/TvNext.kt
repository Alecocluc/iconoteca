package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TvNext: ImageVector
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
                quadTo(758f, 620f, 758f, 607f)
                quadTo(758f, 594f, 768f, 584f)
                quadTo(778f, 574f, 791f, 574f)
                quadTo(804f, 574f, 814f, 584f)
                lineTo(940f, 709f)
                quadTo(949f, 718f, 949f, 730f)
                quadTo(949f, 742f, 940f, 751f)
                lineTo(814f, 877f)
                quadTo(804f, 887f, 791f, 887f)
                quadTo(778f, 887f, 768f, 877f)
                quadTo(758f, 867f, 758f, 853.5f)
                quadTo(758f, 840f, 768f, 830f)
                lineTo(868f, 730f)
                close()
                moveTo(360f, 840f)
                quadTo(347f, 840f, 338.5f, 831.5f)
                quadTo(330f, 823f, 330f, 810f)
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
                quadTo(880f, 460f, 871.5f, 468.5f)
                quadTo(863f, 477f, 850f, 477f)
                lineTo(746f, 477f)
                quadTo(721f, 477f, 703.5f, 494.5f)
                quadTo(686f, 512f, 686f, 537f)
                lineTo(686f, 730f)
                quadTo(686f, 743f, 677.5f, 751.5f)
                quadTo(669f, 760f, 656f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 823f, 621.5f, 831.5f)
                quadTo(613f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                close()
            }
        }.build()
        return _TvNext!!
    }

@Suppress("ObjectPropertyName")
private var _TvNext: ImageVector? = null
