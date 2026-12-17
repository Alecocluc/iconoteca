package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Usb: ImageVector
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
                moveTo(252f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -1.78f, 3.33f)
                lineToRelative(-48f, 32f)
                arcTo(4f, 4f, 0f, false, true, 196f, 160f)
                verticalLineTo(136f)
                horizontalLineTo(72f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineToRelative(-8f)
                horizontalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                horizontalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 72f, 56f)
                horizontalLineToRelative(37.17f)
                arcToRelative(28f, 28f, 0f, true, true, 0f, 16f)
                horizontalLineTo(72f)
                verticalLineToRelative(48f)
                horizontalLineTo(196f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 6.22f, -3.33f)
                lineToRelative(48f, 32f)
                arcTo(4f, 4f, 0f, false, true, 252f, 128f)
                close()
            }
        }.build()
        return _Usb!!
    }

@Suppress("ObjectPropertyName")
private var _Usb: ImageVector? = null
