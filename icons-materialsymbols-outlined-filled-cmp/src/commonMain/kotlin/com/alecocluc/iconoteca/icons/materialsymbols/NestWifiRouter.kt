package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestWifiRouter: ImageVector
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
                quadTo(278f, 840f, 213f, 790f)
                quadTo(148f, 740f, 128f, 660f)
                lineTo(832f, 660f)
                quadTo(812f, 740f, 747f, 790f)
                quadTo(682f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                close()
                moveTo(120f, 600f)
                lineTo(120.5f, 600f)
                lineTo(120f, 600f)
                lineTo(120f, 360f)
                quadTo(120f, 260f, 190f, 190f)
                quadTo(260f, 120f, 360f, 120f)
                lineTo(600f, 120f)
                quadTo(700f, 120f, 770f, 190f)
                quadTo(840f, 260f, 840f, 360f)
                lineTo(840f, 600f)
                lineTo(120f, 600f)
                close()
            }
        }.build()
        return _NestWifiRouter!!
    }

@Suppress("ObjectPropertyName")
private var _NestWifiRouter: ImageVector? = null
