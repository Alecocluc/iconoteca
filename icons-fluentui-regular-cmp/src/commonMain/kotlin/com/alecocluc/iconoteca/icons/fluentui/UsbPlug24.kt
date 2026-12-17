package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.UsbPlug24: ImageVector
    get() {
        if (_UsbPlug24 != null) {
            return _UsbPlug24!!
        }
        _UsbPlug24 = ImageVector.Builder(
            name = "UsbPlug24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 21.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(17f)
                horizontalLineToRelative(-0.75f)
                curveToRelative(-1.19f, 0f, -2.16f, -0.93f, -2.24f, -2.1f)
                verticalLineTo(9.25f)
                curveToRelative(0f, -0.98f, 0.63f, -1.82f, 1.5f, -2.13f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.38f, 0.29f, -0.7f, 0.65f, -0.75f)
                horizontalLineToRelative(6.6f)
                curveToRelative(0.39f, 0f, 0.7f, 0.28f, 0.75f, 0.65f)
                verticalLineTo(7.13f)
                curveToRelative(0.82f, 0.3f, 1.42f, 1.05f, 1.49f, 1.95f)
                verticalLineToRelative(5.67f)
                curveToRelative(0f, 1.2f, -0.92f, 2.17f, -2.1f, 2.24f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4.25f)
                close()
                moveTo(15.25f, 8.5f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.38f, 0f, -0.69f, 0.28f, -0.74f, 0.65f)
                verticalLineToRelative(5.6f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.64f, 0.74f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.75f, -0.65f)
                verticalLineToRelative(-5.6f)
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
        return _UsbPlug24!!
    }

@Suppress("ObjectPropertyName")
private var _UsbPlug24: ImageVector? = null
