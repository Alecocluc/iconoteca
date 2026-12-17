package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NetworkWifi1Bar: ImageVector
    get() {
        if (_NetworkWifi1Bar != null) {
            return _NetworkWifi1Bar!!
        }
        _NetworkWifi1Bar = ImageVector.Builder(
            name = "NetworkWifi1Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(97f, 267f, 220f, 213.5f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 740f, 213.5f)
                quadTo(863f, 267f, 960f, 360f)
                lineTo(480f, 840f)
                close()
                moveTo(344f, 622f)
                quadTo(373f, 599f, 407.5f, 586f)
                quadTo(442f, 573f, 480f, 573f)
                quadTo(518f, 573f, 552.5f, 586f)
                quadTo(587f, 599f, 616f, 622f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(344f, 622f)
                close()
            }
        }.build()
        return _NetworkWifi1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi1Bar: ImageVector? = null
