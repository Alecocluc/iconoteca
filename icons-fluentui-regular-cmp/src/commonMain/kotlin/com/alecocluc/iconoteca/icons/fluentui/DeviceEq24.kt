package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceEq24: ImageVector
    get() {
        if (_DeviceEq24 != null) {
            return _DeviceEq24!!
        }
        _DeviceEq24 = ImageVector.Builder(
            name = "DeviceEq24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(8.25f, 6f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.75f, 0.65f)
                verticalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.49f, 0.1f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.74f, -0.75f)
                close()
                moveToRelative(7.5f, 0f)
                curveToRelative(0.37f, 0f, 0.69f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.49f, 0.1f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.74f, -0.75f)
                close()
                moveToRelative(-11f, 3f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-4.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(14.5f, 0f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.75f, 0.65f)
                verticalLineToRelative(4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-4.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _DeviceEq24!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceEq24: ImageVector? = null
