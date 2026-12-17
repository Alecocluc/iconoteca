package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SignalWifi4Bar: ImageVector
    get() {
        if (_SignalWifi4Bar != null) {
            return _SignalWifi4Bar!!
        }
        _SignalWifi4Bar = ImageVector.Builder(
            name = "SignalWifi4Bar",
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
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(480f, 840f)
                close()
            }
        }.build()
        return _SignalWifi4Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifi4Bar: ImageVector? = null
