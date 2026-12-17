package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Agents32: ImageVector
    get() {
        if (_Agents32 != null) {
            return _Agents32!!
        }
        _Agents32 = ImageVector.Builder(
            name = "Agents32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.77f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.86f, 0.5f)
                lineToRelative(-5.78f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1f)
                lineToRelative(5.67f, 9.81f)
                arcToRelative(1.37f, 1.37f, 0f, false, false, 2.51f, -0.33f)
                lineTo(17.76f, 5.5f)
                arcToRelative(3.37f, 3.37f, 0f, false, true, 6.18f, -0.81f)
                lineToRelative(5.66f, 9.81f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 3f)
                lineToRelative(-5.77f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, -2.6f, 1.5f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4.23f)
                arcToRelative(1f, 1f, 0f, false, false, 0.87f, -0.5f)
                lineToRelative(5.77f, -10f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1f)
                lineTo(22.2f, 5.69f)
                arcToRelative(1.37f, 1.37f, 0f, false, false, -2.5f, 0.33f)
                lineTo(14.24f, 26.5f)
                arcToRelative(3.37f, 3.37f, 0f, false, true, -6.18f, 0.81f)
                lineTo(2.4f, 17.5f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -3f)
                lineToRelative(5.78f, -10f)
                arcToRelative(3f, 3f, 0f, false, true, 2.6f, -1.5f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4.23f)
                close()
            }
        }.build()
        return _Agents32!!
    }

@Suppress("ObjectPropertyName")
private var _Agents32: ImageVector? = null
