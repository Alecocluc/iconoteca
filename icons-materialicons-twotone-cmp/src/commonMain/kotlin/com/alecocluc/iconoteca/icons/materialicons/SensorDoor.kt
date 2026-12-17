package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SensorDoor: ImageVector
    get() {
        if (_SensorDoor != null) {
            return _SensorDoor!!
        }
        _SensorDoor = ImageVector.Builder(
            name = "SensorDoor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(18f, 4f)
                verticalLineToRelative(16f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(12f)
                moveToRelative(-2.5f, 6.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveToRelative(0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveTo(17f, 12.83f, 17f, 12f)
                reflectiveCurveToRelative(-0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                verticalLineToRelative(16f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(12f)
                moveToRelative(0f, -2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2.5f, 8.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveToRelative(0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveTo(17f, 12.83f, 17f, 12f)
                reflectiveCurveToRelative(-0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _SensorDoor!!
    }

@Suppress("ObjectPropertyName")
private var _SensorDoor: ImageVector? = null
