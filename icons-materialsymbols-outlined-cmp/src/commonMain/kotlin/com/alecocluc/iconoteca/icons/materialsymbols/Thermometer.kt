package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Thermometer: ImageVector
    get() {
        if (_Thermometer != null) {
            return _Thermometer!!
        }
        _Thermometer = ImageVector.Builder(
            name = "Thermometer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                quadTo(404.47f, 840f, 351.23f, 786.76f)
                quadTo(298f, 733.53f, 298f, 658f)
                quadTo(298f, 608.9f, 322f, 566.45f)
                quadTo(346f, 524f, 388f, 498f)
                lineTo(388f, 212f)
                quadTo(388f, 173.67f, 414.76f, 146.83f)
                quadTo(441.53f, 120f, 479.76f, 120f)
                quadTo(518f, 120f, 545f, 146.83f)
                quadTo(572f, 173.67f, 572f, 212f)
                lineTo(572f, 498f)
                quadTo(614f, 524f, 638f, 566.45f)
                quadTo(662f, 608.9f, 662f, 658f)
                quadTo(662f, 733.53f, 608.77f, 786.76f)
                quadTo(555.53f, 840f, 480f, 840f)
                close()
                moveTo(480.12f, 781f)
                quadTo(531f, 781f, 566.5f, 745.12f)
                quadTo(602f, 709.25f, 602f, 658f)
                quadTo(602f, 620.19f, 584f, 587.59f)
                quadTo(566f, 555f, 532f, 540f)
                lineTo(512f, 531f)
                lineTo(512f, 212f)
                quadTo(512f, 198.4f, 502.8f, 189.2f)
                quadTo(493.6f, 180f, 480f, 180f)
                quadTo(466.4f, 180f, 457.2f, 189.2f)
                quadTo(448f, 198.4f, 448f, 212f)
                lineTo(448f, 531f)
                lineTo(428f, 540f)
                quadTo(394f, 555f, 376f, 587.59f)
                quadTo(358f, 620.19f, 358f, 658f)
                quadTo(358f, 709.25f, 393.62f, 745.12f)
                quadTo(429.24f, 781f, 480.12f, 781f)
                close()
                moveTo(480f, 658f)
                close()
            }
        }.build()
        return _Thermometer!!
    }

@Suppress("ObjectPropertyName")
private var _Thermometer: ImageVector? = null
