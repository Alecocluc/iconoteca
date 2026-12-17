package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Panorama: ImageVector
    get() {
        if (_Panorama != null) {
            return _Panorama!!
        }
        _Panorama = ImageVector.Builder(
            name = "Panorama",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(446f, 615f)
                lineTo(366f, 503f)
                quadTo(361f, 497f, 354f, 496.5f)
                quadTo(347f, 496f, 342f, 502f)
                lineTo(255f, 616f)
                quadTo(249f, 624f, 253.5f, 632f)
                quadTo(258f, 640f, 267f, 640f)
                lineTo(694f, 640f)
                quadTo(702.5f, 640f, 706.75f, 632f)
                quadTo(711f, 624f, 706f, 616f)
                lineTo(589f, 457f)
                quadTo(584f, 451f, 577f, 451f)
                quadTo(570f, 451f, 565f, 457f)
                lineTo(446f, 615f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Panorama!!
    }

@Suppress("ObjectPropertyName")
private var _Panorama: ImageVector? = null
