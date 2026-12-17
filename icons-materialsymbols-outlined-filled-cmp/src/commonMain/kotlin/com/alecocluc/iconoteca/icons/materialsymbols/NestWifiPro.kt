package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestWifiPro: ImageVector
    get() {
        if (_NestWifiPro != null) {
            return _NestWifiPro!!
        }
        _NestWifiPro = ImageVector.Builder(
            name = "NestWifiPro",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(515.5f, 655.5f)
                quadTo(530f, 641f, 530f, 620f)
                quadTo(530f, 599f, 515.5f, 584.5f)
                quadTo(501f, 570f, 480f, 570f)
                quadTo(459f, 570f, 444.5f, 584.5f)
                quadTo(430f, 599f, 430f, 620f)
                quadTo(430f, 641f, 444.5f, 655.5f)
                quadTo(459f, 670f, 480f, 670f)
                quadTo(501f, 670f, 515.5f, 655.5f)
                close()
                moveTo(360f, 880f)
                quadTo(285f, 880f, 238.5f, 839f)
                quadTo(192f, 798f, 166f, 737f)
                quadTo(139f, 677f, 129.5f, 607.5f)
                quadTo(120f, 538f, 120f, 481f)
                quadTo(120f, 381f, 136f, 306f)
                quadTo(152f, 231f, 193f, 181f)
                quadTo(235f, 130f, 304f, 105f)
                quadTo(373f, 80f, 480f, 80f)
                quadTo(587f, 80f, 656f, 105f)
                quadTo(725f, 130f, 767f, 181f)
                quadTo(808f, 231f, 824f, 306f)
                quadTo(840f, 381f, 840f, 481f)
                quadTo(840f, 538f, 830.5f, 607.5f)
                quadTo(821f, 677f, 794f, 737f)
                quadTo(768f, 798f, 721.5f, 839f)
                quadTo(675f, 880f, 600f, 880f)
                lineTo(360f, 880f)
                close()
            }
        }.build()
        return _NestWifiPro!!
    }

@Suppress("ObjectPropertyName")
private var _NestWifiPro: ImageVector? = null
