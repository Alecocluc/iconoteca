package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TvOff: ImageVector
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
                moveTo(863f, 740f)
                lineTo(820f, 697f)
                lineTo(820f, 180f)
                lineTo(303f, 180f)
                lineTo(243f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 697f)
                quadTo(880f, 710.4f, 875f, 721.2f)
                quadTo(870f, 732f, 863f, 740f)
                close()
                moveTo(158f, 120f)
                lineTo(218f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(652f, 700f)
                lineTo(29f, 77f)
                lineTo(72f, 34f)
                lineTo(879f, 840f)
                lineTo(836f, 883f)
                lineTo(713f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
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
