package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalWifiStatusbar4Bar: ImageVector
    get() {
        if (_SignalWifiStatusbar4Bar != null) {
            return _SignalWifiStatusbar4Bar!!
        }
        _SignalWifiStatusbar4Bar = ImageVector.Builder(
            name = "SignalWifiStatusbar4Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveTo(7.31f, 4f, 3.07f, 5.9f, 0f, 8.98f)
                lineTo(12f, 21f)
                lineTo(24f, 8.98f)
                arcTo(16.88f, 16.88f, 0f, false, false, 12f, 4f)
                close()
            }
        }.build()
        return _SignalWifiStatusbar4Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiStatusbar4Bar: ImageVector? = null
