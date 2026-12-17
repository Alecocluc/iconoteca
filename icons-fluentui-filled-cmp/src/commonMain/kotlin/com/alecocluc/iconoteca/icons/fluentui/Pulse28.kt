package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pulse28: ImageVector
    get() {
        if (_Pulse28 != null) {
            return _Pulse28!!
        }
        _Pulse28 = ImageVector.Builder(
            name = "Pulse28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.04f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, 0.78f)
                lineToRelative(3.7f, 16.5f)
                lineToRelative(3.87f, -11.6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.88f, -0.05f)
                lineTo(22.18f, 13f)
                horizontalLineTo(25f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.93f, -0.63f)
                lineToRelative(-0.98f, -2.46f)
                lineToRelative(-4.14f, 12.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.93f, -0.09f)
                lineTo(9.86f, 7.94f)
                lineToRelative(-1.9f, 6.35f)
                arcTo(1f, 1f, 0f, false, true, 7f, 15f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.26f)
                lineToRelative(2.78f, -9.29f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -0.7f)
                close()
            }
        }.build()
        return _Pulse28!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse28: ImageVector? = null
