package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.UsbOff16: ImageVector
    get() {
        if (_UsbOff16 != null) {
            return _UsbOff16!!
        }
        _UsbOff16 = ImageVector.Builder(
            name = "UsbOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(9.22f, 9.93f)
                lineToRelative(-0.21f, 0.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.26f, 0.57f)
                verticalLineToRelative(1.51f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1.62f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.14f, -0.16f)
                lineTo(4.28f, 9.77f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.78f, -1.7f)
                verticalLineToRelative(-0.82f)
                arcTo(1.25f, 1.25f, 0f, false, true, 4.25f, 5f)
                horizontalLineToRelative(0.05f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(4.35f, 5.1f)
                curveToRelative(0f, 0.4f, -0.2f, 0.77f, -0.5f, 1f)
                verticalLineToRelative(0.82f)
                curveToRelative(0f, 0.21f, 0.1f, 0.42f, 0.26f, 0.56f)
                lineToRelative(1.99f, 1.73f)
                verticalLineToRelative(-2.4f)
                lineTo(5.5f, 6.2f)
                verticalLineToRelative(0.05f)
                close()
                moveToRelative(7f, -3.25f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                verticalLineToRelative(0.57f)
                curveToRelative(0f, 0.65f, -0.28f, 1.27f, -0.78f, 1.7f)
                lineToRelative(-0.98f, 0.85f)
                lineToRelative(-1.06f, -1.07f)
                lineToRelative(1.06f, -0.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.26f, -0.56f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(7.59f, 0.72f)
                curveToRelative(0.2f, -0.3f, 0.63f, -0.3f, 0.83f, 0f)
                lineToRelative(1f, 1.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 3f)
                horizontalLineToRelative(-0.25f)
                verticalLineToRelative(3.63f)
                lineToRelative(-1.5f, -1.5f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, -0.78f)
                lineToRelative(1f, -1.5f)
                close()
            }
        }.build()
        return _UsbOff16!!
    }

@Suppress("ObjectPropertyName")
private var _UsbOff16: ImageVector? = null
