package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleTruck20: ImageVector
    get() {
        if (_VehicleTruck20 != null) {
            return _VehicleTruck20!!
        }
        _VehicleTruck20 = ImageVector.Builder(
            name = "VehicleTruck20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(5f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-5f, 0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(9f, 14.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(7f, 16f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(2f)
                close()
                moveTo(3f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(16f)
                verticalLineTo(9.75f)
                curveToRelative(0f, -0.2f, -0.03f, -0.41f, -0.07f, -0.61f)
                lineToRelative(-0.76f, -3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.72f, 5f)
                horizontalLineTo(6.28f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.45f, 1.14f)
                lineToRelative(-0.76f, 3f)
                curveToRelative(-0.04f, 0.2f, -0.07f, 0.4f, -0.07f, 0.6f)
                verticalLineTo(15f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4f)
                close()
                moveToRelative(2f, 11f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0.14f, -6f)
                lineToRelative(0.66f, -2.62f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.28f, 6f)
                horizontalLineToRelative(7.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.38f)
                lineTo(14.86f, 9f)
                horizontalLineTo(5.14f)
                close()
            }
        }.build()
        return _VehicleTruck20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruck20: ImageVector? = null
