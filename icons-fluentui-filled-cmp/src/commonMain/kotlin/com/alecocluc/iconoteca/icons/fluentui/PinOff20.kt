package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PinOff20: ImageVector
    get() {
        if (_PinOff20 != null) {
            return _PinOff20!!
        }
        _PinOff20 = ImageVector.Builder(
            name = "PinOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6.9f, 7.6f)
                lineTo(4.02f, 8.75f)
                arcToRelative(1f, 1f, 0f, false, false, -0.34f, 1.64f)
                lineTo(6.3f, 13f)
                lineTo(3f, 16.3f)
                verticalLineToRelative(0.7f)
                horizontalLineToRelative(0.7f)
                lineTo(7f, 13.7f)
                lineToRelative(2.61f, 2.62f)
                arcToRelative(1f, 1f, 0f, false, false, 1.64f, -0.34f)
                lineToRelative(1.15f, -2.88f)
                lineToRelative(4.75f, 4.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(14.01f, 7.73f)
                lineToRelative(-3.24f, 1.62f)
                lineTo(8.5f, 6.38f)
                lineToRelative(1.62f, -3.24f)
                arcToRelative(2f, 2f, 0f, false, true, 3.2f, -0.52f)
                lineToRelative(4.06f, 4.05f)
                arcToRelative(2f, 2f, 0f, false, true, -0.52f, 3.2f)
                close()
            }
        }.build()
        return _PinOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff20: ImageVector? = null
