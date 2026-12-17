package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.UsbStick24: ImageVector
    get() {
        if (_UsbStick24 != null) {
            return _UsbStick24!!
        }
        _UsbStick24 = ImageVector.Builder(
            name = "UsbStick24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.27f, 2f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                verticalLineTo(7.13f)
                curveToRelative(0.82f, 0.3f, 1.42f, 1.05f, 1.49f, 1.95f)
                verticalLineToRelative(10.67f)
                curveToRelative(0f, 1.2f, -0.92f, 2.17f, -2.1f, 2.24f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-1.19f, 0f, -2.16f, -0.93f, -2.24f, -2.1f)
                verticalLineTo(9.25f)
                curveToRelative(0f, -0.98f, 0.63f, -1.82f, 1.5f, -2.13f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.38f, 0.29f, -0.7f, 0.65f, -0.75f)
                horizontalLineToRelative(6.6f)
                close()
                moveToRelative(-0.02f, 6.5f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.38f, 0f, -0.69f, 0.28f, -0.74f, 0.65f)
                verticalLineToRelative(10.6f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.64f, 0.74f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.75f, -0.65f)
                verticalLineTo(9.25f)
                curveToRelative(0f, -0.38f, -0.28f, -0.7f, -0.64f, -0.74f)
                lineToRelative(-0.1f, -0.01f)
                close()
                moveToRelative(-0.73f, -5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(7f)
                horizontalLineToRelative(5f)
                verticalLineTo(3.5f)
                close()
            }
        }.build()
        return _UsbStick24!!
    }

@Suppress("ObjectPropertyName")
private var _UsbStick24: ImageVector? = null
