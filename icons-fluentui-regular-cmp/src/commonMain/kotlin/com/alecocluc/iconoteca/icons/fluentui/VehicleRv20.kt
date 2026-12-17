package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleRv20: ImageVector
    get() {
        if (_VehicleRv20 != null) {
            return _VehicleRv20!!
        }
        _VehicleRv20 = ImageVector.Builder(
            name = "VehicleRv20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-0.78f)
                lineToRelative(1.14f, 3.03f)
                arcTo(2f, 2f, 0f, false, true, 19f, 12f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-0.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.9f, 0f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.9f, 0f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                close()
                moveTo(6.5f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(3f, 13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(0.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.9f, 0f)
                horizontalLineToRelative(3.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.9f, 0f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(1f, -9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(8f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(9f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4.28f)
                lineToRelative(-1.13f, -3f)
                horizontalLineTo(13f)
                close()
                moveTo(8f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.9f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveTo(5f, 8f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _VehicleRv20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleRv20: ImageVector? = null
