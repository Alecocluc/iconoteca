package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleSubway20: ImageVector
    get() {
        if (_VehicleSubway20 != null) {
            return _VehicleSubway20!!
        }
        _VehicleSubway20 = ImageVector.Builder(
            name = "VehicleSubway20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 14f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(5f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(8.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -2.68f, 2.98f)
                lineToRelative(2.38f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.4f, 0.92f)
                lineTo(11.9f, 17f)
                horizontalLineTo(8.1f)
                lineToRelative(-4.4f, 1.96f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.4f, -0.92f)
                lineToRelative(2.38f, -1.06f)
                arcTo(3f, 3f, 0f, false, true, 3f, 14f)
                verticalLineTo(6f)
                close()
                moveToRelative(9.01f, 10f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6.01f)
                close()
                moveTo(4f, 6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(12f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
            }
        }.build()
        return _VehicleSubway20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleSubway20: ImageVector? = null
