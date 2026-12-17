package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwise16: ImageVector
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
                moveTo(12.5f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -7.85f, -3f)
                horizontalLineToRelative(1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                verticalLineToRelative(0.78f)
                arcToRelative(6f, 6f, 0f, true, true, -1.94f, 5.32f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.49f, -0.2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12.5f, 8f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise16: ImageVector? = null
