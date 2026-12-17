package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Directions32: ImageVector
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
                moveToRelative(4.95f, 1.41f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-10.5f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 3.54f)
                lineToRelative(10.5f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.54f, 0f)
                lineToRelative(10.5f, -10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -3.54f)
                lineToRelative(-10.5f, -10.5f)
                close()
                moveToRelative(-0.98f, 5.06f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineTo(18.6f, 14f)
                horizontalLineTo(16.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                horizontalLineToRelative(2.09f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _Directions32!!
    }

@Suppress("ObjectPropertyName")
private var _Directions32: ImageVector? = null
