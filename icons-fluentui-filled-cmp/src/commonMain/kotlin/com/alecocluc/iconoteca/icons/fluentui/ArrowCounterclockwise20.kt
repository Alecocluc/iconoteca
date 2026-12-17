package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwise20: ImageVector
    get() {
        if (_ArrowCounterclockwise20 != null) {
            return _ArrowCounterclockwise20!!
        }
        _ArrowCounterclockwise20 = ImageVector.Builder(
            name = "ArrowCounterclockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, -9.97f, -4.5f)
                horizontalLineToRelative(1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.16f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -2.5f, 5.31f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0.06f)
                verticalLineTo(10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise20: ImageVector? = null
