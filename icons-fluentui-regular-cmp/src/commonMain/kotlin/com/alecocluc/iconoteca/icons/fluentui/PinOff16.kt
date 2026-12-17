package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PinOff16: ImageVector
    get() {
        if (_PinOff16 != null) {
            return _PinOff16!!
        }
        _PinOff16 = ImageVector.Builder(
            name = "PinOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.56f, 10.27f)
                lineToRelative(4.59f, 4.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(4.58f, 4.59f)
                lineToRelative(-0.08f, 0.15f)
                lineToRelative(-2.8f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.2f, 0.82f)
                lineToRelative(2.14f, 2.15f)
                lineToRelative(-2.64f, 2.65f)
                lineTo(2f, 14f)
                lineToRelative(0.85f, -0.15f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.15f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.82f, -0.2f)
                lineToRelative(0.94f, -2.8f)
                lineToRelative(0.15f, -0.08f)
                close()
                moveToRelative(-0.74f, -0.74f)
                lineToRelative(-0.06f, 0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.23f, 0.28f)
                lineToRelative(-0.75f, 2.23f)
                lineToRelative(-3.85f, -3.85f)
                lineToRelative(2.23f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.28f, -0.23f)
                lineToRelative(0.03f, -0.06f)
                lineToRelative(2.35f, 2.35f)
                close()
                moveToRelative(3.9f, -2.09f)
                lineToRelative(-2.06f, 1.1f)
                lineToRelative(0.74f, 0.74f)
                lineToRelative(1.79f, -0.96f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.35f, -2.38f)
                lineToRelative(-3.48f, -3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.39f, 0.36f)
                lineToRelative(-0.95f, 1.8f)
                lineToRelative(0.73f, 0.73f)
                lineToRelative(1.1f, -2.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, -0.12f)
                lineToRelative(3.49f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, 0.8f)
                close()
            }
        }.build()
        return _PinOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff16: ImageVector? = null
