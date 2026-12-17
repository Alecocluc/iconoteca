package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NestWifiRouter: ImageVector
    get() {
        if (_NestWifiRouter != null) {
            return _NestWifiRouter!!
        }
        _NestWifiRouter = ImageVector.Builder(
            name = "NestWifiRouter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(180f, 600f)
                lineTo(780f, 600f)
                lineTo(780f, 360f)
                quadTo(780f, 285f, 727.5f, 232.5f)
                quadTo(675f, 180f, 600f, 180f)
                lineTo(360f, 180f)
                quadTo(285f, 180f, 232.5f, 232.5f)
                quadTo(180f, 285f, 180f, 360f)
                lineTo(180f, 600f)
                close()
                moveTo(191f, 660f)
                quadTo(210f, 717f, 259f, 748.5f)
                quadTo(308f, 780f, 360f, 780f)
                lineTo(600f, 780f)
                quadTo(653f, 780f, 701.5f, 748.5f)
                quadTo(750f, 717f, 769f, 660f)
                lineTo(191f, 660f)
                close()
                moveTo(480f, 600f)
                close()
            }
        }.build()
        return _NestWifiRouter!!
    }

@Suppress("ObjectPropertyName")
private var _NestWifiRouter: ImageVector? = null
