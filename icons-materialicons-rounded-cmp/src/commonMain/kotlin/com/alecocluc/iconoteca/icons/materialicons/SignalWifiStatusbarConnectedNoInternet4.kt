package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SignalWifiStatusbarConnectedNoInternet4: ImageVector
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
                moveTo(22.92f, 8f)
                horizontalLineTo(17f)
                verticalLineToRelative(7.99f)
                lineToRelative(-4.29f, 4.3f)
                curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.42f, 0f)
                lineTo(0.73f, 9.71f)
                curveTo(0.32f, 9.3f, 0.35f, 8.63f, 0.79f, 8.24f)
                curveTo(3.78f, 5.6f, 7.7f, 4f, 12f, 4f)
                curveToRelative(4.16f, 0f, 7.97f, 1.51f, 10.92f, 4f)
                close()
                moveTo(20f, 18f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(0f, -8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _SignalWifiStatusbarConnectedNoInternet4!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiStatusbarConnectedNoInternet4: ImageVector? = null
