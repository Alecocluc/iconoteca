package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Usb: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 160f, 64f)
                close()
                moveToRelative(40f, 32f)
                verticalLineToRelative(64f)
                lineToRelative(48f, -32f)
                close()
                moveToRelative(-48f, 72f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(176f)
                arcTo(8f, 8f, 0f, false, false, 152f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252.44f, 121.34f)
                lineToRelative(-48f, -32f)
                arcTo(8f, 8f, 0f, false, false, 192f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(72f)
                verticalLineTo(72f)
                horizontalLineToRelative(33f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -16f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 72f)
                verticalLineToRelative(48f)
                horizontalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(56f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(120f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(8f)
                horizontalLineTo(72f)
                verticalLineTo(136f)
                horizontalLineTo(192f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 12.44f, 6.66f)
                lineToRelative(48f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.32f)
                close()
                moveTo(136f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 136f, 48f)
                close()
                moveTo(120f, 176f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(32f)
                horizontalLineTo(120f)
                close()
                moveToRelative(88f, -30.95f)
                verticalLineTo(111f)
                lineToRelative(25.58f, 17f)
                close()
            }
        }.build()
        return _Usb!!
    }

@Suppress("ObjectPropertyName")
private var _Usb: ImageVector? = null
