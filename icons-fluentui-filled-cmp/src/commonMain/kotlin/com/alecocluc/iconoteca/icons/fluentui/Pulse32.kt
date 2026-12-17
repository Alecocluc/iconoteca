package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pulse32: ImageVector
    get() {
        if (_Pulse32 != null) {
            return _Pulse32!!
        }
        _Pulse32 = ImageVector.Builder(
            name = "Pulse32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.53f, 5f)
                curveToRelative(0.55f, 0.01f, 1.02f, 0.38f, 1.17f, 0.91f)
                lineToRelative(4.36f, 15.44f)
                lineToRelative(3.25f, -10.47f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.33f, -0.15f)
                lineToRelative(2.16f, 4.77f)
                horizontalLineToRelative(2.95f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(24f)
                curveToRelative(-0.49f, 0f, -0.94f, -0.29f, -1.14f, -0.73f)
                lineToRelative(-1.14f, -2.51f)
                lineToRelative(-3.53f, 11.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.4f, -0.03f)
                lineTo(11.4f, 10.5f)
                lineToRelative(-2.21f, 6.65f)
                curveToRelative(-0.17f, 0.5f, -0.65f, 0.85f, -1.19f, 0.85f)
                horizontalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineTo(7.1f)
                lineToRelative(3.21f, -9.65f)
                curveToRelative(0.18f, -0.52f, 0.67f, -0.86f, 1.22f, -0.85f)
                close()
            }
        }.build()
        return _Pulse32!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse32: ImageVector? = null
