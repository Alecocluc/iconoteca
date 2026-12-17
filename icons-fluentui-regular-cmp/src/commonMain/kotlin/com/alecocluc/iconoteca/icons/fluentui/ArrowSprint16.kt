package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSprint16: ImageVector
    get() {
        if (_ArrowSprint16 != null) {
            return _ArrowSprint16!!
        }
        _ArrowSprint16 = ImageVector.Builder(
            name = "ArrowSprint16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.16f, 5f)
                horizontalLineTo(10f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -2f, 1f)
                horizontalLineToRelative(5.3f)
                lineToRelative(-0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.64f, -0.65f)
                horizontalLineTo(8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                close()
                moveToRelative(-3.74f, 6f)
                curveToRelative(0.25f, 0.38f, 0.56f, 0.71f, 0.91f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.76f)
                close()
            }
        }.build()
        return _ArrowSprint16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSprint16: ImageVector? = null
