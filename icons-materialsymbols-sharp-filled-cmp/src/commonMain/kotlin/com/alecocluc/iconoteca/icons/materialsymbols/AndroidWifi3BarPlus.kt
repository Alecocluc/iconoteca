package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AndroidWifi3BarPlus: ImageVector
    get() {
        if (_AndroidWifi3BarPlus != null) {
            return _AndroidWifi3BarPlus!!
        }
        _AndroidWifi3BarPlus = ImageVector.Builder(
            name = "AndroidWifi3BarPlus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(770f, 816f)
                lineTo(770f, 736f)
                lineTo(690f, 736f)
                lineTo(690f, 676f)
                lineTo(770f, 676f)
                lineTo(770f, 596f)
                lineTo(830f, 596f)
                lineTo(830f, 676f)
                lineTo(910f, 676f)
                lineTo(910f, 736f)
                lineTo(830f, 736f)
                lineTo(830f, 816f)
                lineTo(770f, 816f)
                close()
                moveTo(114f, 415f)
                lineTo(36f, 336f)
                quadTo(127f, 251f, 241f, 206f)
                quadTo(355f, 161f, 480f, 161f)
                quadTo(605f, 161f, 719f, 206f)
                quadTo(833f, 251f, 924f, 336f)
                lineTo(846f, 415f)
                quadTo(771f, 346f, 676.5f, 309f)
                quadTo(582f, 272f, 480f, 272f)
                quadTo(378f, 272f, 283.5f, 309f)
                quadTo(189f, 346f, 114f, 415f)
                close()
                moveTo(284f, 587f)
                lineTo(213f, 515f)
                quadTo(269f, 466f, 337.5f, 440f)
                quadTo(406f, 414f, 480f, 414f)
                quadTo(550f, 414f, 616f, 437.5f)
                quadTo(682f, 461f, 736f, 506f)
                quadTo(710f, 514f, 687f, 529f)
                quadTo(664f, 544f, 645f, 564f)
                quadTo(608f, 541f, 566.5f, 528.5f)
                quadTo(525f, 516f, 480f, 516f)
                quadTo(426f, 516f, 376f, 534f)
                quadTo(326f, 552f, 284f, 587f)
                close()
                moveTo(480f, 786f)
                lineTo(386f, 690f)
                quadTo(406f, 676f, 430f, 667.5f)
                quadTo(454f, 659f, 480f, 659f)
                quadTo(506f, 659f, 530f, 667.5f)
                quadTo(554f, 676f, 574f, 690f)
                lineTo(480f, 786f)
                close()
            }
        }.build()
        return _AndroidWifi3BarPlus!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidWifi3BarPlus: ImageVector? = null
