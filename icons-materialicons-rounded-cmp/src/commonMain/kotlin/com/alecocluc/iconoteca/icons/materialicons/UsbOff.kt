package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.UsbOff: ImageVector
    get() {
        if (_UsbOff != null) {
            return _UsbOff!!
        }
        _UsbOff = ImageVector.Builder(
            name = "UsbOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.6f, 5.2f)
                lineToRelative(2f, -2.67f)
                curveToRelative(0.2f, -0.27f, 0.6f, -0.27f, 0.8f, 0f)
                lineToRelative(2f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.8f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.8f)
                close()
                moveToRelative(5.9f, 6.8f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(1.17f)
                lineToRelative(1.77f, 1.77f)
                curveToRelative(0.14f, -0.28f, 0.23f, -0.6f, 0.23f, -0.94f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(4.99f, 9.9f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-5.9f, -5.9f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.28f)
                curveToRelative(0.6f, 0.34f, 1f, 0.98f, 1f, 1.72f)
                curveToRelative(0f, 1.2f, -1.07f, 2.16f, -2.31f, 1.98f)
                curveToRelative(-0.88f, -0.13f, -1.59f, -0.88f, -1.68f, -1.77f)
                curveToRelative(-0.08f, -0.83f, 0.33f, -1.55f, 0.99f, -1.93f)
                verticalLineTo(16f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-2.28f)
                curveToRelative(-0.6f, -0.34f, -1f, -0.98f, -1f, -1.72f)
                curveToRelative(0f, -0.59f, 0.26f, -1.13f, 0.68f, -1.5f)
                lineTo(2.1f, 4.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveTo(11f, 13.83f)
                lineToRelative(-2.51f, -2.51f)
                curveToRelative(-0.14f, 0.16f, -0.31f, 0.29f, -0.49f, 0.4f)
                verticalLineTo(14f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.17f)
                close()
            }
        }.build()
        return _UsbOff!!
    }

@Suppress("ObjectPropertyName")
private var _UsbOff: ImageVector? = null
