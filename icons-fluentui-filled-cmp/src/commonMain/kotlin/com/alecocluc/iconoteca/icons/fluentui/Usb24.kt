package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Usb24: ImageVector
    get() {
        if (_Usb24 != null) {
            return _Usb24!!
        }
        _Usb24 = ImageVector.Builder(
            name = "Usb24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.36f, 1.37f)
                curveToRelative(0.29f, -0.49f, 1f, -0.49f, 1.28f, 0f)
                lineToRelative(1.5f, 2.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 13.5f, 5f)
                horizontalLineTo(13f)
                verticalLineToRelative(8.23f)
                lineTo(16.51f, 10f)
                curveToRelative(0.29f, -0.27f, 0.46f, -0.63f, 0.49f, -1.01f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.13f, 2.48f)
                lineToRelative(-4.38f, 4.01f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13f, 16.6f)
                verticalLineToRelative(1.67f)
                arcToRelative(2f, 2f, 0f, true, true, -2.03f, 0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.46f, -0.8f)
                lineToRelative(-4.38f, -4f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 10.89f)
                verticalLineToRelative(-0.17f)
                arcToRelative(2f, 2f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(0.17f)
                curveToRelative(0f, 0.42f, 0.18f, 0.82f, 0.49f, 1.1f)
                lineTo(11f, 15.24f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.64f, -1.14f)
                lineToRelative(1.5f, -2.5f)
                close()
            }
        }.build()
        return _Usb24!!
    }

@Suppress("ObjectPropertyName")
private var _Usb24: ImageVector? = null
