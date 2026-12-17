package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PinOff48: ImageVector
    get() {
        if (_PinOff48 != null) {
            return _PinOff48!!
        }
        _PinOff48 = ImageVector.Builder(
            name = "PinOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.7f, 18.48f)
                lineTo(4.63f, 6.38f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.76f)
                lineToRelative(37f, 37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(29.52f, 31.3f)
                lineToRelative(-2.16f, 6.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -4.54f, 1.05f)
                lineTo(17f, 32.77f)
                lineTo(7.77f, 42f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.77f)
                lineTo(15.23f, 31f)
                lineToRelative(-5.82f, -5.82f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.05f, -4.54f)
                lineToRelative(6.25f, -2.16f)
                close()
                moveToRelative(10.86f, 10.85f)
                lineToRelative(-8.89f, -8.89f)
                lineToRelative(-7.4f, 2.56f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.1f, 0.41f)
                lineTo(24.6f, 36.82f)
                curveToRelative(0.13f, 0.13f, 0.35f, 0.08f, 0.41f, -0.1f)
                lineToRelative(2.56f, -7.4f)
                close()
                moveToRelative(12.54f, -7.78f)
                lineToRelative(-8.83f, 4.42f)
                lineToRelative(1.86f, 1.86f)
                lineToRelative(8.09f, -4.04f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 1.23f, -7.6f)
                lineTo(31.82f, 5.54f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -7.61f, 1.23f)
                lineToRelative(-4.04f, 8.09f)
                lineToRelative(1.86f, 1.86f)
                lineToRelative(4.42f, -8.83f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.6f, -0.58f)
                lineToRelative(10.63f, 10.63f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.58f, 3.6f)
                close()
            }
        }.build()
        return _PinOff48!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff48: ImageVector? = null
