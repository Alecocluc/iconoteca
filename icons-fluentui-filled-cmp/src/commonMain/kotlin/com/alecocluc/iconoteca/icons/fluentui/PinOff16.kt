package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PinOff16: ImageVector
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
                moveToRelative(3.63f, -1.95f)
                lineToRelative(-1.79f, 0.96f)
                lineTo(6.72f, 4.6f)
                lineToRelative(0.95f, -1.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.39f, -0.34f)
                lineToRelative(3.48f, 3.5f)
                curveToRelative(0.71f, 0.7f, 0.54f, 1.9f, -0.35f, 2.37f)
                close()
            }
        }.build()
        return _PinOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff16: ImageVector? = null
