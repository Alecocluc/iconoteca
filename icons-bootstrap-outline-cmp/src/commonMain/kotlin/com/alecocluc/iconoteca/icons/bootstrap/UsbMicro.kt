package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.UsbMicro: ImageVector
    get() {
        if (_UsbMicro != null) {
            return _UsbMicro!!
        }
        _UsbMicro = ImageVector.Builder(
            name = "UsbMicro",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.707f, 4f)
                arcTo(1f, 1f, 0f, false, false, 2f, 4.293f)
                lineTo(0.293f, 6f)
                arcTo(1f, 1f, 0f, false, false, 0f, 6.707f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6.707f)
                arcTo(1f, 1f, 0f, false, false, 15.707f, 6f)
                lineTo(14f, 4.293f)
                arcTo(1f, 1f, 0f, false, false, 13.293f, 4f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(10.586f)
                lineTo(15f, 6.707f)
                verticalLineTo(11f)
                horizontalLineTo(1f)
                verticalLineTo(6.707f)
                close()
            }
        }.build()
        return _UsbMicro!!
    }

@Suppress("ObjectPropertyName")
private var _UsbMicro: ImageVector? = null
