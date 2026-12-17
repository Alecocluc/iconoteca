package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pulse32: ImageVector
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
                moveTo(11.52f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, 0.73f)
                lineToRelative(4.58f, 16.65f)
                lineToRelative(3.5f, -11.67f)
                arcToRelative(1f, 1f, 0f, false, true, 1.88f, -0.1f)
                lineTo(24.67f, 16f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.92f, -0.62f)
                lineToRelative(-1.43f, -3.41f)
                lineToRelative(-3.7f, 12.32f)
                arcToRelative(1f, 1f, 0f, false, true, -1.91f, -0.02f)
                lineTo(11.43f, 9.52f)
                lineTo(8.95f, 17.3f)
                arcTo(1f, 1f, 0f, false, true, 8f, 18f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.27f)
                lineToRelative(3.28f, -10.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.97f, -0.7f)
                close()
            }
        }.build()
        return _Pulse32!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse32: ImageVector? = null
