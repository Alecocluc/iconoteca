package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.WifiChannel: ImageVector
    get() {
        if (_WifiChannel != null) {
            return _WifiChannel!!
        }
        _WifiChannel = ImageVector.Builder(
            name = "WifiChannel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 21f)
                curveToRelative(0.5f, -2.53f, 2f, -6f, 3f, -6f)
                reflectiveCurveToRelative(2.5f, 3.53f, 3f, 6f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-7.99f, 0f)
                curveToRelative(0.61f, -5.27f, 2f, -9.82f, 2.99f, -10.87f)
                curveToRelative(0.98f, 1.05f, 2.38f, 5.61f, 2.99f, 10.87f)
                horizontalLineTo(5.01f)
                close()
                moveTo(16f, 13f)
                curveToRelative(-0.99f, 0f, -1.82f, 0.62f, -2.5f, 1.5f)
                curveToRelative(0.57f, -4.77f, 1.54f, -8.62f, 2.5f, -9.44f)
                curveToRelative(0.97f, 0.81f, 1.91f, 4.67f, 2.49f, 9.43f)
                curveTo(17.81f, 13.62f, 16.98f, 13f, 16f, 13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3f)
                curveToRelative(-2.51f, 0f, -3.77f, 5.61f, -4.4f, 10.57f)
                curveTo(10.79f, 10.66f, 9.61f, 8f, 8f, 8f)
                curveTo(4.43f, 8f, 3f, 21f, 3f, 21f)
                horizontalLineToRelative(2.01f)
                curveToRelative(0.61f, -5.27f, 2f, -9.82f, 2.99f, -10.87f)
                curveToRelative(0.98f, 1.05f, 2.38f, 5.61f, 2.99f, 10.87f)
                horizontalLineTo(13f)
                curveToRelative(0.5f, -2.53f, 2f, -6f, 3f, -6f)
                reflectiveCurveToRelative(2.5f, 3.53f, 3f, 6f)
                horizontalLineToRelative(2f)
                reflectiveCurveToRelative(-0.5f, -18f, -5f, -18f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(-0.99f, 0f, -1.82f, 0.62f, -2.5f, 1.5f)
                curveToRelative(0.57f, -4.77f, 1.54f, -8.62f, 2.5f, -9.44f)
                curveToRelative(0.97f, 0.81f, 1.91f, 4.67f, 2.49f, 9.43f)
                curveTo(17.81f, 13.62f, 16.98f, 13f, 16f, 13f)
                close()
            }
        }.build()
        return _WifiChannel!!
    }

@Suppress("ObjectPropertyName")
private var _WifiChannel: ImageVector? = null
