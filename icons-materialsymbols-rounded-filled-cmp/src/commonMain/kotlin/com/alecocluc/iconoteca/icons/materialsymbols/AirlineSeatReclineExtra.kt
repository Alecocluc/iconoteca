package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirlineSeatReclineExtra: ImageVector
    get() {
        if (_AirlineSeatReclineExtra != null) {
            return _AirlineSeatReclineExtra!!
        }
        _AirlineSeatReclineExtra = ImageVector.Builder(
            name = "AirlineSeatReclineExtra",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 220f)
                quadTo(271f, 220f, 251f, 200f)
                quadTo(231f, 180f, 231f, 151f)
                quadTo(231f, 122f, 251f, 101f)
                quadTo(271f, 80f, 300f, 80f)
                quadTo(329f, 80f, 350f, 101f)
                quadTo(371f, 122f, 371f, 151f)
                quadTo(371f, 180f, 350f, 200f)
                quadTo(329f, 220f, 300f, 220f)
                close()
                moveTo(527f, 780f)
                lineTo(276f, 780f)
                quadTo(250f, 780f, 231.5f, 763f)
                quadTo(213f, 746f, 208f, 720f)
                lineTo(122f, 291f)
                quadTo(119f, 277f, 128.5f, 266f)
                quadTo(138f, 255f, 152f, 255f)
                quadTo(163f, 255f, 172f, 262f)
                quadTo(181f, 269f, 183f, 280f)
                lineTo(265f, 720f)
                lineTo(527f, 720f)
                quadTo(540f, 720f, 548.5f, 728.5f)
                quadTo(557f, 737f, 557f, 750f)
                quadTo(557f, 763f, 548.5f, 771.5f)
                quadTo(540f, 780f, 527f, 780f)
                close()
                moveTo(782f, 854f)
                lineTo(679f, 675f)
                lineTo(365f, 675f)
                quadTo(339f, 675f, 318.5f, 660f)
                quadTo(298f, 645f, 293f, 620f)
                lineTo(246f, 372f)
                quadTo(237f, 326f, 269f, 290.5f)
                quadTo(301f, 255f, 349f, 255f)
                quadTo(384f, 255f, 409f, 277.5f)
                quadTo(434f, 300f, 441f, 334f)
                lineTo(487f, 574f)
                lineTo(653f, 574f)
                quadTo(673f, 574f, 688f, 586f)
                quadTo(703f, 598f, 713f, 615f)
                lineTo(835f, 824f)
                quadTo(841f, 835f, 837.5f, 847f)
                quadTo(834f, 859f, 823f, 865f)
                quadTo(812f, 871f, 800f, 868f)
                quadTo(788f, 865f, 782f, 854f)
                close()
            }
        }.build()
        return _AirlineSeatReclineExtra!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatReclineExtra: ImageVector? = null
