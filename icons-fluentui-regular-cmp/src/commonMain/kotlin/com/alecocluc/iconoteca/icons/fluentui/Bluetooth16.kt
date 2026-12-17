package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bluetooth16: ImageVector
    get() {
        if (_Bluetooth16 != null) {
            return _Bluetooth16!!
        }
        _Bluetooth16 = ImageVector.Builder(
            name = "Bluetooth16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.29f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.53f, 0.06f)
                lineToRelative(4f, 3.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.78f)
                lineTo(8.29f, 8f)
                lineToRelative(3.53f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.78f)
                lineToRelative(-4f, 3.25f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 14.5f)
                verticalLineTo(9.05f)
                lineToRelative(-3.18f, 2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, -0.78f)
                lineTo(6.71f, 8f)
                lineTo(3.18f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.64f, -0.78f)
                lineTo(7f, 6.95f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.2f, 0.11f, -0.37f, 0.29f, -0.45f)
                close()
                moveToRelative(0.71f, 8f)
                verticalLineToRelative(4.4f)
                lineToRelative(2.7f, -2.2f)
                lineTo(8f, 9.05f)
                close()
                moveToRelative(0f, -2.1f)
                lineToRelative(2.7f, -2.2f)
                lineTo(8f, 2.55f)
                verticalLineToRelative(4.4f)
                close()
            }
        }.build()
        return _Bluetooth16!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth16: ImageVector? = null
