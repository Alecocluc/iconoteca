package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalWifiConnectedNoInternet4: ImageVector
    get() {
        if (_SignalWifiConnectedNoInternet4 != null) {
            return _SignalWifiConnectedNoInternet4!!
        }
        _SignalWifiConnectedNoInternet4 = ImageVector.Builder(
            name = "SignalWifiConnectedNoInternet4",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 8.98f)
                arcTo(16.88f, 16.88f, 0f, false, false, 12f, 4f)
                curveTo(7.31f, 4f, 3.07f, 5.9f, 0f, 8.98f)
                lineTo(12f, 21f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(8.99f)
                lineTo(24f, 8.98f)
                close()
                moveTo(19.59f, 14f)
                lineToRelative(-2.09f, 2.09f)
                lineToRelative(-0.3f, -0.3f)
                lineTo(15.41f, 14f)
                lineTo(14f, 15.41f)
                lineToRelative(1.79f, 1.79f)
                lineToRelative(0.3f, 0.3f)
                lineTo(14f, 19.59f)
                lineTo(15.41f, 21f)
                lineToRelative(2.09f, -2.08f)
                lineTo(19.59f, 21f)
                lineTo(21f, 19.59f)
                lineToRelative(-2.08f, -2.09f)
                lineTo(21f, 15.41f)
                lineTo(19.59f, 14f)
                close()
            }
        }.build()
        return _SignalWifiConnectedNoInternet4!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiConnectedNoInternet4: ImageVector? = null
