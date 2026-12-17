package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Timer20: ImageVector
    get() {
        if (_Timer20 != null) {
            return _Timer20!!
        }
        _Timer20 = ImageVector.Builder(
            name = "Timer20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(7.66f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, 0.7f)
                lineToRelative(1.41f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, -0.7f)
                lineToRelative(-1.41f, -1.42f)
                close()
                moveTo(9.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
            }
        }.build()
        return _Timer20!!
    }

@Suppress("ObjectPropertyName")
private var _Timer20: ImageVector? = null
