package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Directions32: ImageVector
    get() {
        if (_Directions32 != null) {
            return _Directions32!!
        }
        _Directions32 = ImageVector.Builder(
            name = "Directions32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.82f, 2.32f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 0f)
                lineToRelative(10.5f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 6.36f)
                lineToRelative(-10.5f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.36f, 0f)
                lineToRelative(-10.5f, -10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -6.36f)
                lineToRelative(10.5f, -10.5f)
                close()
                moveToRelative(5.39f, 6.47f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.42f)
                lineToRelative(1.8f, 1.8f)
                horizontalLineTo(16.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(2.09f)
                lineToRelative(-1.8f, 1.78f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-3.5f, -3.5f)
                close()
            }
        }.build()
        return _Directions32!!
    }

@Suppress("ObjectPropertyName")
private var _Directions32: ImageVector? = null
