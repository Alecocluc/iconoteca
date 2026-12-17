package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowClockwise20: ImageVector
    get() {
        if (_ArrowClockwise20 != null) {
            return _ArrowClockwise20!!
        }
        _ArrowClockwise20 = ImageVector.Builder(
            name = "ArrowClockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 10f)
                arcToRelative(6f, 6f, 0f, false, true, 9.97f, -4.5f)
                horizontalLineToRelative(-1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.16f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 2.5f, 5.31f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.06f)
                verticalLineTo(10f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
            }
        }.build()
        return _ArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise20: ImageVector? = null
