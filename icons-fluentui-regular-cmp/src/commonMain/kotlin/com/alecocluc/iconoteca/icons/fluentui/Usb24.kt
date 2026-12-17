package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Usb24: ImageVector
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
                moveTo(11.36f, 1.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, 0f)
                lineToRelative(1.24f, 2f)
                arcTo(0.75f, 0.75f, 0f, false, true, 13.25f, 5f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(8.5f)
                lineToRelative(3.2f, -3.05f)
                curveToRelative(0.35f, -0.33f, 0.55f, -0.8f, 0.55f, -1.27f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(18f)
                verticalLineToRelative(0.68f)
                curveToRelative(0f, 0.89f, -0.36f, 1.74f, -1f, 2.35f)
                lineToRelative(-3.7f, 3.52f)
                curveToRelative(-0.35f, 0.33f, -0.55f, 0.8f, -0.55f, 1.27f)
                verticalLineToRelative(1.83f)
                arcToRelative(2f, 2f, 0f, true, true, -1.5f, 0f)
                curveToRelative(-0.05f, -0.42f, -0.24f, -0.8f, -0.54f, -1.1f)
                lineTo(7f, 13.53f)
                curveTo(6.36f, 12.92f, 6f, 12.07f, 6f, 11.18f)
                verticalLineToRelative(-0.85f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 1.5f, 0f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 0.48f, 0.2f, 0.94f, 0.54f, 1.27f)
                lineToRelative(3.21f, 3.05f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, -1.15f)
                lineToRelative(1.24f, -2f)
                close()
            }
        }.build()
        return _Usb24!!
    }

@Suppress("ObjectPropertyName")
private var _Usb24: ImageVector? = null
