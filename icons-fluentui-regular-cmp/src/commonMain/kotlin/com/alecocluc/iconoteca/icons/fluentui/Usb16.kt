package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Usb16: ImageVector
    get() {
        if (_Usb16 != null) {
            return _Usb16!!
        }
        _Usb16 = ImageVector.Builder(
            name = "Usb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.6f, 1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, 0f)
                lineToRelative(0.75f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.8f)
                horizontalLineTo(8.5f)
                verticalLineTo(8.4f)
                lineToRelative(2.15f, -1.84f)
                arcTo(1f, 1f, 0f, false, false, 11f, 5.8f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                verticalLineToRelative(0.81f)
                arcToRelative(2f, 2f, 0f, false, true, -0.7f, 1.52f)
                lineToRelative(-2.45f, 2.1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.35f, 0.76f)
                verticalLineToRelative(1.9f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -0.35f, -0.66f)
                lineTo(4.7f, 9.33f)
                arcTo(2f, 2f, 0f, false, true, 4f, 7.8f)
                verticalLineToRelative(-0.94f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(0.94f)
                curveToRelative(0f, 0.3f, 0.13f, 0.57f, 0.35f, 0.76f)
                lineTo(7.5f, 10.4f)
                verticalLineTo(3f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.8f)
                lineToRelative(0.75f, -1f)
                close()
            }
        }.build()
        return _Usb16!!
    }

@Suppress("ObjectPropertyName")
private var _Usb16: ImageVector? = null
