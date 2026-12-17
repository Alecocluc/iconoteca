package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TvOff: ImageVector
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
                lineTo(880f, 685f)
                quadTo(880f, 695f, 874.5f, 702f)
                quadTo(869f, 709f, 861f, 712f)
                quadTo(853f, 715f, 844.5f, 714f)
                quadTo(836f, 713f, 829f, 706f)
                lineTo(294f, 171f)
                quadTo(287f, 164f, 286f, 155.5f)
                quadTo(285f, 147f, 288f, 139f)
                quadTo(291f, 131f, 298f, 125.5f)
                quadTo(305f, 120f, 315f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                close()
                moveTo(158f, 120f)
                lineTo(158f, 206f)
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
                quadTo(630f, 823f, 621.5f, 831.5f)
                quadTo(613f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347f, 840f, 338.5f, 831.5f)
                quadTo(330f, 823f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98.5f, 138f)
                quadTo(117f, 120f, 140f, 120f)
                lineTo(158f, 120f)
                close()
            }
        }.build()
        return _TvOff!!
    }

@Suppress("ObjectPropertyName")
private var _TvOff: ImageVector? = null
