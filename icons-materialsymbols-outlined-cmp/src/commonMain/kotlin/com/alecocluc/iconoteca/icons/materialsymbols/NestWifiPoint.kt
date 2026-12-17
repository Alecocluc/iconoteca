package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NestWifiPoint: ImageVector
    get() {
        if (_NestWifiPoint != null) {
            return _NestWifiPoint!!
        }
        _NestWifiPoint = ImageVector.Builder(
            name = "NestWifiPoint",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 180f)
                quadTo(285f, 180f, 232.5f, 232.5f)
                quadTo(180f, 285f, 180f, 360f)
                lineTo(180f, 600f)
                quadTo(180f, 617f, 183f, 631.5f)
                quadTo(186f, 646f, 190f, 660f)
                lineTo(770f, 660f)
                quadTo(774f, 646f, 777f, 631.5f)
                quadTo(780f, 617f, 780f, 600f)
                lineTo(780f, 360f)
                quadTo(780f, 285f, 727.5f, 232.5f)
                quadTo(675f, 180f, 600f, 180f)
                lineTo(360f, 180f)
                close()
                moveTo(360f, 840f)
                quadTo(260f, 840f, 190f, 770f)
                quadTo(120f, 700f, 120f, 600f)
                lineTo(120f, 360f)
                quadTo(120f, 260f, 190f, 190f)
                quadTo(260f, 120f, 360f, 120f)
                lineTo(600f, 120f)
                quadTo(700f, 120f, 770f, 190f)
                quadTo(840f, 260f, 840f, 360f)
                lineTo(840f, 600f)
                quadTo(840f, 700f, 770f, 770f)
                quadTo(700f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                close()
                moveTo(370f, 780f)
                quadTo(370f, 766f, 378f, 758f)
                quadTo(386f, 750f, 400f, 750f)
                quadTo(414f, 750f, 422f, 758f)
                quadTo(430f, 766f, 430f, 780f)
                lineTo(530f, 780f)
                quadTo(530f, 766f, 538f, 758f)
                quadTo(546f, 750f, 560f, 750f)
                quadTo(574f, 750f, 582f, 758f)
                quadTo(590f, 766f, 590f, 780f)
                quadTo(635f, 780f, 671f, 765f)
                quadTo(707f, 750f, 733f, 720f)
                lineTo(670f, 720f)
                quadTo(670f, 734f, 662f, 742f)
                quadTo(654f, 750f, 640f, 750f)
                quadTo(626f, 750f, 618f, 742f)
                quadTo(610f, 734f, 610f, 720f)
                lineTo(510f, 720f)
                quadTo(510f, 734f, 502f, 742f)
                quadTo(494f, 750f, 480f, 750f)
                quadTo(466f, 750f, 458f, 742f)
                quadTo(450f, 734f, 450f, 720f)
                lineTo(350f, 720f)
                quadTo(350f, 734f, 342f, 742f)
                quadTo(334f, 750f, 320f, 750f)
                quadTo(306f, 750f, 298f, 742f)
                quadTo(290f, 734f, 290f, 720f)
                lineTo(227f, 720f)
                quadTo(253f, 750f, 289f, 765f)
                quadTo(325f, 780f, 370f, 780f)
                close()
                moveTo(360f, 660f)
                lineTo(780f, 660f)
                lineTo(180f, 660f)
                lineTo(360f, 660f)
                close()
            }
        }.build()
        return _NestWifiPoint!!
    }

@Suppress("ObjectPropertyName")
private var _NestWifiPoint: ImageVector? = null
