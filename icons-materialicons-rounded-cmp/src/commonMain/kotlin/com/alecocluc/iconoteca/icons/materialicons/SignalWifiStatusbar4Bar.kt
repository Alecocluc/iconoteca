package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SignalWifiStatusbar4Bar: ImageVector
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
                curveTo(7.7f, 4f, 3.78f, 5.6f, 0.79f, 8.24f)
                curveTo(0.35f, 8.63f, 0.32f, 9.3f, 0.73f, 9.71f)
                lineToRelative(10.56f, 10.58f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0f)
                lineTo(23.27f, 9.71f)
                curveToRelative(0.41f, -0.41f, 0.38f, -1.08f, -0.06f, -1.47f)
                arcTo(16.871f, 16.871f, 0f, false, false, 12f, 4f)
                close()
            }
        }.build()
        return _SignalWifiStatusbar4Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiStatusbar4Bar: ImageVector? = null
