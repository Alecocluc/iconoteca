package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Usb: ImageVector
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
                moveTo(251.2f, 118.4f)
                lineToRelative(-48f, -36f)
                arcTo(12f, 12f, 0f, false, false, 184f, 92f)
                verticalLineToRelative(24f)
                horizontalLineTo(76f)
                verticalLineTo(76f)
                horizontalLineToRelative(26.06f)
                arcToRelative(36f, 36f, 0f, true, false, 0f, -24f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 72f)
                verticalLineToRelative(44f)
                horizontalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(52f)
                verticalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(120f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(4f)
                horizontalLineTo(76f)
                verticalLineTo(140f)
                horizontalLineTo(184f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 19.2f, 9.6f)
                lineToRelative(48f, -36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -19.2f)
                close()
                moveTo(136f, 52f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 136f, 52f)
                close()
                moveTo(124f, 180f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(124f)
                close()
                moveToRelative(84f, -40f)
                verticalLineTo(116f)
                lineToRelative(16f, 12f)
                close()
            }
        }.build()
        return _Usb!!
    }

@Suppress("ObjectPropertyName")
private var _Usb: ImageVector? = null
