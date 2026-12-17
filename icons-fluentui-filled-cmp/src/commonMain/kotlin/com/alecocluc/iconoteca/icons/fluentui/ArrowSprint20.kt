package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSprint20: ImageVector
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
                moveTo(10f, 6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(6.44f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.72f, -0.72f)
                horizontalLineTo(10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 4.03f, -2.5f)
                horizontalLineToRelative(-1.8f)
                arcToRelative(3f, 3f, 0f, false, false, -2.24f, -5f)
                close()
                moveToRelative(-7.25f, 6f)
                horizontalLineToRelative(2.64f)
                curveToRelative(0.38f, 0.59f, 0.87f, 1.1f, 1.45f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _ArrowSprint20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSprint20: ImageVector? = null
