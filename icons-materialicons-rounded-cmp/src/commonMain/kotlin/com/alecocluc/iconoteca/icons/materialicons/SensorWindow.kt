package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SensorWindow: ImageVector
    get() {
        if (_SensorWindow != null) {
            return _SensorWindow!!
        }
        _SensorWindow = ImageVector.Builder(
            name = "SensorWindow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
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
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(7f, 19f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-6f)
                horizontalLineTo(7f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(3f, -9f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _SensorWindow!!
    }

@Suppress("ObjectPropertyName")
private var _SensorWindow: ImageVector? = null
