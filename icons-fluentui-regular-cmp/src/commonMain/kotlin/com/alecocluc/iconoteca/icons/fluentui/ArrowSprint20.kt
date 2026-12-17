package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSprint20: ImageVector
    get() {
        if (_ArrowSprint20 != null) {
            return _ArrowSprint20!!
        }
        _ArrowSprint20 = ImageVector.Builder(
            name = "ArrowSprint20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(7.3f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(17.29f, 14f)
                horizontalLineTo(10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 3.74f, -2f)
                horizontalLineToRelative(-1.29f)
                arcTo(3.49f, 3.49f, 0f, false, false, 10f, 6f)
                close()
                moveToRelative(-7.5f, 7f)
                horizontalLineToRelative(3.26f)
                curveToRelative(0.31f, 0.38f, 0.67f, 0.72f, 1.08f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _ArrowSprint20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSprint20: ImageVector? = null
