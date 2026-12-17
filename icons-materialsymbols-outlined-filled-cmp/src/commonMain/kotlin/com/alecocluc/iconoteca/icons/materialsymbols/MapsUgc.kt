package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MapsUgc: ImageVector
    get() {
        if (_MapsUgc != null) {
            return _MapsUgc!!
        }
        _MapsUgc = ImageVector.Builder(
            name = "MapsUgc",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 920f)
                lineTo(112f, 665f)
                quadTo(92f, 622f, 83f, 576.5f)
                quadTo(74f, 531f, 74f, 483f)
                quadTo(74f, 399f, 105.5f, 326f)
                quadTo(137f, 253f, 192f, 198f)
                quadTo(247f, 143f, 320f, 111.5f)
                quadTo(393f, 80f, 477f, 80f)
                quadTo(561f, 80f, 634f, 111.5f)
                quadTo(707f, 143f, 762f, 198f)
                quadTo(817f, 253f, 848.5f, 326f)
                quadTo(880f, 399f, 880f, 483f)
                quadTo(880f, 567f, 848.5f, 640f)
                quadTo(817f, 713f, 762f, 768f)
                quadTo(707f, 823f, 634f, 854.5f)
                quadTo(561f, 886f, 477f, 886f)
                quadTo(429f, 886f, 383.5f, 877f)
                quadTo(338f, 868f, 295f, 848f)
                lineTo(40f, 920f)
                close()
                moveTo(447f, 644f)
                lineTo(507f, 644f)
                lineTo(507f, 517f)
                lineTo(635f, 517f)
                lineTo(635f, 457f)
                lineTo(507f, 457f)
                lineTo(507f, 329f)
                lineTo(447f, 329f)
                lineTo(447f, 457f)
                lineTo(319f, 457f)
                lineTo(319f, 517f)
                lineTo(447f, 517f)
                lineTo(447f, 644f)
                close()
            }
        }.build()
        return _MapsUgc!!
    }

@Suppress("ObjectPropertyName")
private var _MapsUgc: ImageVector? = null
