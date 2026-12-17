package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bluetooth28: ImageVector
    get() {
        if (_Bluetooth28 != null) {
            return _Bluetooth28!!
        }
        _Bluetooth28 = ImageVector.Builder(
            name = "Bluetooth28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.62f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.09f, 0.21f)
                lineToRelative(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.07f, 1.48f)
                lineTo(15.56f, 14f)
                lineToRelative(5.08f, 4.23f)
                arcToRelative(1f, 1f, 0f, false, true, 0.07f, 1.48f)
                lineToRelative(-6f, 6f)
                arcTo(1f, 1f, 0f, false, true, 13f, 25f)
                verticalLineToRelative(-8.86f)
                lineToRelative(-4.36f, 3.63f)
                arcToRelative(1f, 1f, 0f, true, true, -1.28f, -1.54f)
                lineTo(12.44f, 14f)
                lineTo(7.36f, 9.77f)
                arcToRelative(1f, 1f, 0f, true, true, 1.28f, -1.54f)
                lineTo(13f, 11.86f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.62f, -0.92f)
                close()
                moveTo(15f, 16.14f)
                verticalLineToRelative(6.45f)
                lineToRelative(3.52f, -3.52f)
                lineTo(15f, 16.14f)
                close()
                moveToRelative(0f, -4.28f)
                lineToRelative(3.52f, -2.93f)
                lineTo(15f, 5.41f)
                verticalLineToRelative(6.46f)
                close()
            }
        }.build()
        return _Bluetooth28!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth28: ImageVector? = null
