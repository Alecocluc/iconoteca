package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DeviceUnknown: ImageVector
    get() {
        if (_DeviceUnknown != null) {
            return _DeviceUnknown!!
        }
        _DeviceUnknown = ImageVector.Builder(
            name = "DeviceUnknown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 19f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(6f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveTo(12f, 6.72f)
                curveToRelative(1.96f, 0f, 3.5f, 1.51f, 3.5f, 3.47f)
                curveToRelative(0f, 2.26f, -2.62f, 2.49f, -2.62f, 4.45f)
                horizontalLineToRelative(-1.76f)
                curveToRelative(0f, -2.88f, 2.63f, -2.7f, 2.63f, -4.45f)
                curveToRelative(0f, -0.93f, -0.82f, -1.75f, -1.75f, -1.75f)
                reflectiveCurveToRelative(-1.75f, 0.82f, -1.75f, 1.75f)
                horizontalLineTo(8.5f)
                curveToRelative(0f, -1.95f, 1.54f, -3.47f, 3.5f, -3.47f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(6f, -15f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 18f)
                horizontalLineTo(7f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(14f)
                close()
                moveTo(12f, 8.44f)
                curveToRelative(0.93f, 0f, 1.75f, 0.82f, 1.75f, 1.75f)
                curveToRelative(0f, 1.75f, -2.63f, 1.57f, -2.63f, 4.45f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0f, -1.96f, 2.62f, -2.19f, 2.62f, -4.45f)
                curveToRelative(0f, -1.96f, -1.54f, -3.47f, -3.5f, -3.47f)
                reflectiveCurveToRelative(-3.5f, 1.52f, -3.5f, 3.47f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0f, -0.93f, 0.82f, -1.75f, 1.75f, -1.75f)
                close()
            }
        }.build()
        return _DeviceUnknown!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceUnknown: ImageVector? = null
