package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PinOff48: ImageVector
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
                moveToRelative(29.52f, 31.3f)
                lineToRelative(12.1f, 12.08f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.76f, -1.76f)
                lineToRelative(-37f, -37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(12.09f, 12.1f)
                lineToRelative(-6.25f, 2.16f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -1.05f, 4.54f)
                lineTo(15.23f, 31f)
                lineTo(6f, 40.23f)
                verticalLineTo(42f)
                horizontalLineToRelative(1.77f)
                lineTo(17f, 32.77f)
                lineToRelative(5.82f, 5.82f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 4.54f, -1.05f)
                lineToRelative(2.16f, -6.25f)
                close()
                moveToRelative(11.7f, -7.51f)
                lineToRelative(-8.09f, 4.04f)
                lineToRelative(-12.96f, -12.96f)
                lineToRelative(4.04f, -8.09f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 7.6f, -1.23f)
                lineToRelative(10.64f, 10.63f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -1.23f, 7.61f)
                close()
            }
        }.build()
        return _PinOff48!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff48: ImageVector? = null
