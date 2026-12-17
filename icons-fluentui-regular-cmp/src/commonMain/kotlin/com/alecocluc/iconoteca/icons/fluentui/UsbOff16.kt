package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.UsbOff16: ImageVector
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
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(8.78f, 9.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.28f, 0.7f)
                verticalLineToRelative(1.9f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -0.35f, -0.66f)
                lineTo(4.7f, 9.33f)
                arcTo(2f, 2f, 0f, false, true, 4f, 7.8f)
                verticalLineToRelative(-0.95f)
                arcToRelative(1f, 1f, 0f, false, true, 0.31f, -1.84f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(4.33f, 5.04f)
                arcToRelative(1f, 1f, 0f, false, true, -0.48f, 0.67f)
                verticalLineToRelative(0.95f)
                curveToRelative(0f, 0.3f, 0.13f, 0.57f, 0.35f, 0.76f)
                lineTo(7.5f, 10.4f)
                verticalLineToRelative(-2.2f)
                lineTo(5.48f, 6.19f)
                close()
                moveTo(12f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                verticalLineToRelative(0.81f)
                arcToRelative(2f, 2f, 0f, false, true, -0.7f, 1.52f)
                lineToRelative(-1f, 0.85f)
                lineToRelative(-0.7f, -0.7f)
                lineToRelative(1.05f, -0.91f)
                arcTo(1f, 1f, 0f, false, false, 11f, 5.8f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                close()
                moveTo(7.6f, 1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, 0f)
                lineToRelative(0.75f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.8f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(3.38f)
                lineToRelative(-1f, -1f)
                verticalLineTo(3f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.8f)
                lineToRelative(0.75f, -1f)
                close()
            }
        }.build()
        return _UsbOff16!!
    }

@Suppress("ObjectPropertyName")
private var _UsbOff16: ImageVector? = null
