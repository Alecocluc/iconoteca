package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bluetooth32: ImageVector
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
                moveTo(15.25f, 2.1f)
                curveToRelative(0.46f, -0.2f, 0.99f, -0.1f, 1.35f, 0.23f)
                lineToRelative(7f, 6.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.02f, 1.85f)
                lineTo(17.63f, 16f)
                lineToRelative(5.95f, 5.32f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.02f, 1.85f)
                lineToRelative(-7f, 6.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.1f, -0.92f)
                verticalLineToRelative(-9.96f)
                lineToRelative(-4.92f, 4.4f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.66f, -1.87f)
                lineTo(13.87f, 16f)
                lineToRelative(-5.95f, -5.32f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.66f, -1.86f)
                lineToRelative(4.92f, 4.39f)
                verticalLineTo(3.25f)
                curveToRelative(0f, -0.5f, 0.3f, -0.95f, 0.75f, -1.15f)
                close()
                moveTo(17f, 18.8f)
                verticalLineToRelative(7.08f)
                lineToRelative(3.9f, -3.61f)
                lineToRelative(-3.9f, -3.48f)
                close()
                moveToRelative(0f, -5.6f)
                lineToRelative(3.9f, -3.47f)
                lineTo(17f, 6.12f)
                verticalLineToRelative(7.09f)
                close()
            }
        }.build()
        return _Bluetooth32!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth32: ImageVector? = null
