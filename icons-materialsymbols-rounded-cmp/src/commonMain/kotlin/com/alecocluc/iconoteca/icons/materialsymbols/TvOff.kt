package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TvOff: ImageVector
    get() {
        if (_TvOff != null) {
            return _TvOff!!
        }
        _TvOff = ImageVector.Builder(
            name = "TvOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 180f)
                lineTo(880f, 675f)
                quadTo(880f, 690f, 870.68f, 697.5f)
                quadTo(861.36f, 705f, 850.18f, 705f)
                quadTo(839f, 705f, 829.5f, 697.32f)
                quadTo(820f, 689.63f, 820f, 675f)
                lineTo(820f, 180f)
                lineTo(304f, 180f)
                quadTo(289f, 180f, 281.5f, 170.68f)
                quadTo(274f, 161.36f, 274f, 150.18f)
                quadTo(274f, 139f, 281.5f, 129.5f)
                quadTo(289f, 120f, 304f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                close()
                moveTo(158f, 120f)
                lineTo(218f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(652f, 700f)
                lineTo(50f, 98f)
                quadTo(41f, 89f, 41.5f, 76.5f)
                quadTo(42f, 64f, 51f, 55f)
                quadTo(60f, 46f, 72f, 46f)
                quadTo(84f, 46f, 93f, 55f)
                lineTo(858f, 819f)
                quadTo(867f, 828f, 867f, 840f)
                quadTo(867f, 852f, 858f, 861f)
                quadTo(849f, 870f, 836.5f, 870f)
                quadTo(824f, 870f, 815f, 861f)
                lineTo(713f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 822.75f, 621.38f, 831.37f)
                quadTo(612.75f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347.25f, 840f, 338.63f, 831.37f)
                quadTo(330f, 822.75f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98.5f, 138f)
                quadTo(117f, 120f, 140f, 120f)
                lineTo(158f, 120f)
                close()
                moveTo(421f, 470f)
                close()
                moveTo(564f, 442f)
                close()
            }
        }.build()
        return _TvOff!!
    }

@Suppress("ObjectPropertyName")
private var _TvOff: ImageVector? = null
