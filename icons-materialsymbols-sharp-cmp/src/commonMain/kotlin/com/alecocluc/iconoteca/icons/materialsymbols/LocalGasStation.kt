package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LocalGasStation: ImageVector
    get() {
        if (_LocalGasStation != null) {
            return _LocalGasStation!!
        }
        _LocalGasStation = ImageVector.Builder(
            name = "LocalGasStation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 120f)
                lineTo(549f, 120f)
                lineTo(549f, 468f)
                lineTo(664f, 468f)
                lineTo(664f, 788f)
                lineTo(770f, 788f)
                lineTo(770f, 442f)
                quadTo(759f, 448f, 747f, 451f)
                quadTo(735f, 454f, 723f, 454f)
                quadTo(683.52f, 454f, 656.26f, 426.74f)
                quadTo(629f, 399.48f, 629f, 360f)
                quadTo(629f, 328.39f, 647f, 303.19f)
                quadTo(665f, 278f, 695f, 270f)
                lineTo(600f, 175f)
                lineTo(636f, 140f)
                lineTo(789f, 293f)
                quadTo(803f, 307f, 811.5f, 323.5f)
                quadTo(820f, 340f, 820f, 360f)
                lineTo(820f, 840f)
                lineTo(614f, 840f)
                lineTo(614f, 518f)
                lineTo(549f, 518f)
                lineTo(549f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 408f)
                lineTo(489f, 408f)
                lineTo(489f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 408f)
                close()
                moveTo(723f, 404f)
                quadTo(741f, 404f, 754f, 391f)
                quadTo(767f, 378f, 767f, 360f)
                quadTo(767f, 342f, 754f, 329f)
                quadTo(741f, 316f, 723f, 316f)
                quadTo(705f, 316f, 692f, 329f)
                quadTo(679f, 342f, 679f, 360f)
                quadTo(679f, 378f, 692f, 391f)
                quadTo(705f, 404f, 723f, 404f)
                close()
                moveTo(220f, 780f)
                lineTo(489f, 780f)
                lineTo(489f, 468f)
                lineTo(220f, 468f)
                lineTo(220f, 780f)
                close()
                moveTo(489f, 780f)
                lineTo(220f, 780f)
                lineTo(489f, 780f)
                close()
            }
        }.build()
        return _LocalGasStation!!
    }

@Suppress("ObjectPropertyName")
private var _LocalGasStation: ImageVector? = null
