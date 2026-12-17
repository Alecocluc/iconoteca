package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwise16: ImageVector
    get() {
        if (_ArrowCounterclockwise16 != null) {
            return _ArrowCounterclockwise16!!
        }
        _ArrowCounterclockwise16 = ImageVector.Builder(
            name = "ArrowCounterclockwise16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8f)
                arcToRelative(5f, 5f, 0f, false, false, -9f, -3f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(2.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1.53f)
                arcTo(5.99f, 5.99f, 0f, false, true, 14f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, -11.97f, 0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, -0.08f)
                arcTo(5f, 5f, 0f, false, false, 13f, 8f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise16: ImageVector? = null
