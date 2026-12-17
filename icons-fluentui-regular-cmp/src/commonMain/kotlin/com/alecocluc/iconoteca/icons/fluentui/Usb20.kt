package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Usb20: ImageVector
    get() {
        if (_Usb20 != null) {
            return _Usb20!!
        }
        _Usb20 = ImageVector.Builder(
            name = "Usb20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.58f, 1.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, 0f)
                lineToRelative(1.25f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.76f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(7.39f)
                lineToRelative(3.16f, -2.82f)
                arcToRelative(1f, 1f, 0f, false, false, 0.34f, -0.74f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(0.83f)
                arcToRelative(2f, 2f, 0f, false, true, -0.67f, 1.5f)
                lineToRelative(-3.5f, 3.1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.33f, 0.74f)
                verticalLineToRelative(1.9f)
                arcToRelative(2f, 2f, 0f, true, true, -1f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -0.34f, -0.64f)
                lineToRelative(-3.49f, -3.1f)
                arcTo(2f, 2f, 0f, false, true, 5f, 9.82f)
                verticalLineTo(8.9f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(0.92f)
                arcToRelative(1f, 1f, 0f, false, false, 0.34f, 0.74f)
                lineTo(9.5f, 13.4f)
                verticalLineTo(4f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, -0.76f)
                lineToRelative(1.25f, -2f)
                close()
            }
        }.build()
        return _Usb20!!
    }

@Suppress("ObjectPropertyName")
private var _Usb20: ImageVector? = null
