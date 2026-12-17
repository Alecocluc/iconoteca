package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NetworkWifi3Bar: ImageVector
    get() {
        if (_NetworkWifi3Bar != null) {
            return _NetworkWifi3Bar!!
        }
        _NetworkWifi3Bar = ImageVector.Builder(
            name = "NetworkWifi3Bar",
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
                moveTo(197f, 474f)
                quadTo(259f, 425f, 329f, 398f)
                quadTo(399f, 371f, 480f, 371f)
                quadTo(561f, 371f, 631.5f, 398f)
                quadTo(702f, 425f, 764f, 474f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(197f, 474f)
                close()
            }
        }.build()
        return _NetworkWifi3Bar!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi3Bar: ImageVector? = null
