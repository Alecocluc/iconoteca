package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleTractor20: ImageVector
    get() {
        if (_VehicleTractor20 != null) {
            return _VehicleTractor20!!
        }
        _VehicleTractor20 = ImageVector.Builder(
            name = "VehicleTractor20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.3f, 4.67f)
                arcTo(2f, 2f, 0f, false, true, 6.27f, 3f)
                horizontalLineToRelative(2.46f)
                arcToRelative(2f, 2f, 0f, false, true, 1.97f, 1.67f)
                lineTo(11.26f, 8f)
                horizontalLineTo(13f)
                verticalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, -0.08f, 0.7f)
                arcTo(3f, 3f, 0f, true, true, 13f, 15f)
                horizontalLineToRelative(-2.42f)
                arcToRelative(5f, 5f, 0f, true, true, -6.94f, -6.41f)
                lineToRelative(0.66f, -3.92f)
                close()
                moveTo(10.84f, 9f)
                horizontalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, true, 1.9f, 5f)
                horizontalLineToRelative(2.27f)
                arcTo(3f, 3f, 0f, false, true, 17f, 12.17f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4.15f)
                close()
                moveTo(9.71f, 4.84f)
                arcTo(1f, 1f, 0f, false, false, 8.73f, 4f)
                horizontalLineTo(6.27f)
                arcToRelative(1f, 1f, 0f, false, false, -0.99f, 0.84f)
                lineToRelative(-0.55f, 3.32f)
                arcTo(5f, 5f, 0f, false, true, 6f, 8f)
                horizontalLineToRelative(4.24f)
                lineToRelative(-0.53f, -3.16f)
                close()
                moveTo(6f, 9f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(8f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _VehicleTractor20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTractor20: ImageVector? = null
