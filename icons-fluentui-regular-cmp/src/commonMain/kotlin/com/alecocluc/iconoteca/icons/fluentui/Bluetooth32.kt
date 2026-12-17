package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bluetooth32: ImageVector
    get() {
        if (_Bluetooth32 != null) {
            return _Bluetooth32!!
        }
        _Bluetooth32 = ImageVector.Builder(
            name = "Bluetooth32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.6f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.08f, 0.19f)
                lineToRelative(7f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.46f)
                lineTo(17.47f, 16f)
                lineToRelative(6.21f, 5.77f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.46f)
                lineToRelative(-7f, 6.5f)
                arcTo(1f, 1f, 0f, false, true, 15f, 29f)
                verticalLineTo(18.3f)
                lineToRelative(-5.32f, 4.93f)
                arcToRelative(1f, 1f, 0f, true, true, -1.36f, -1.46f)
                lineTo(14.53f, 16f)
                lineToRelative(-6.21f, -5.77f)
                arcToRelative(1f, 1f, 0f, false, true, 1.36f, -1.46f)
                lineTo(15f, 13.7f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.6f, -0.92f)
                close()
                moveTo(17f, 18.3f)
                verticalLineToRelative(8.42f)
                lineToRelative(4.53f, -4.21f)
                lineTo(17f, 18.3f)
                close()
                moveToRelative(0f, -4.58f)
                lineToRelative(4.53f, -4.21f)
                lineTo(17f, 5.3f)
                verticalLineToRelative(8.4f)
                close()
            }
        }.build()
        return _Bluetooth32!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth32: ImageVector? = null
