package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowPrevious20: ImageVector
    get() {
        if (_ArrowPrevious20 != null) {
            return _ArrowPrevious20!!
        }
        _ArrowPrevious20 = ImageVector.Builder(
            name = "ArrowPrevious20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.41f)
                verticalLineToRelative(9.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.09f)
                verticalLineTo(5.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 5f)
                close()
                moveToRelative(7.85f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.63f, -0.06f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, 0.63f)
                lineToRelative(0.06f, 0.07f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, -0.63f)
                lineToRelative(-0.06f, -0.07f)
                lineTo(9.71f, 10f)
                lineToRelative(4.14f, -4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ArrowPrevious20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowPrevious20: ImageVector? = null
