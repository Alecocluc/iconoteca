package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Usb: ImageVector
    get() {
        if (_Usb != null) {
            return _Usb!!
        }
        _Usb = ImageVector.Builder(
            name = "Usb",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250.22f, 124.67f)
                lineToRelative(-48f, -32f)
                arcTo(4f, 4f, 0f, false, false, 196f, 96f)
                verticalLineToRelative(28f)
                horizontalLineTo(68f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(36.29f)
                arcToRelative(28f, 28f, 0f, true, false, 0f, -8f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 72f)
                verticalLineToRelative(52f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(60f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(132f)
                horizontalLineTo(196f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 2.11f, 3.53f)
                arcToRelative(4f, 4f, 0f, false, false, 4.11f, -0.2f)
                lineToRelative(48f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.66f)
                close()
                moveTo(136f, 44f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 136f, 44f)
                close()
                moveTo(116f, 176f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
                moveToRelative(88f, -23.47f)
                verticalLineTo(103.47f)
                lineTo(240.79f, 128f)
                close()
            }
        }.build()
        return _Usb!!
    }

@Suppress("ObjectPropertyName")
private var _Usb: ImageVector? = null
