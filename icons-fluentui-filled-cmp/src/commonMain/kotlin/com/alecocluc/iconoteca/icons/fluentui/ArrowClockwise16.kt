package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowClockwise16: ImageVector
    get() {
        if (_ArrowClockwise16 != null) {
            return _ArrowClockwise16!!
        }
        _ArrowClockwise16 = ImageVector.Builder(
            name = "ArrowClockwise16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 7.85f, -3f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.78f)
                arcToRelative(6f, 6f, 0f, true, false, 1.94f, 5.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, -0.2f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3.5f, 8f)
                close()
            }
        }.build()
        return _ArrowClockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise16: ImageVector? = null
