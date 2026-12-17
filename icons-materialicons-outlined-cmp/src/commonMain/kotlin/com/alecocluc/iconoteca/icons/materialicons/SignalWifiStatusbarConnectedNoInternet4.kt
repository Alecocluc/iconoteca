package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalWifiStatusbarConnectedNoInternet4: ImageVector
    get() {
        if (_SignalWifiStatusbarConnectedNoInternet4 != null) {
            return _SignalWifiStatusbarConnectedNoInternet4!!
        }
        _SignalWifiStatusbarConnectedNoInternet4 = ImageVector.Builder(
            name = "SignalWifiStatusbarConnectedNoInternet4",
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
                lineToRelative(5f, -5.01f)
                verticalLineTo(8f)
                horizontalLineToRelative(5.92f)
                curveTo(19.97f, 5.51f, 16.16f, 4f, 12f, 4f)
                close()
                moveToRelative(7f, 14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 10f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _SignalWifiStatusbarConnectedNoInternet4!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiStatusbarConnectedNoInternet4: ImageVector? = null
