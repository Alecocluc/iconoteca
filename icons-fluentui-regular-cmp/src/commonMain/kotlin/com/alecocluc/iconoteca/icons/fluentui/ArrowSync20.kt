package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSync20: ImageVector
    get() {
        if (_ArrowSync20 != null) {
            return _ArrowSync20!!
        }
        _ArrowSync20 = ImageVector.Builder(
            name = "ArrowSync20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.41f, 3.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.71f)
                lineTo(9.3f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -4.08f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.8f)
                arcTo(6.5f, 6.5f, 0f, false, true, 10.14f, 3.5f)
                lineTo(8.59f, 5.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.12f, -2.11f)
                close()
                moveTo(8.6f, 16.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.71f)
                lineToRelative(2.12f, 2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1f, -1f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 4.07f, -13.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.59f, 0.8f)
                arcTo(6.5f, 6.5f, 0f, false, true, 9.86f, 16.5f)
                lineToRelative(1.55f, -1.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-2.12f, 2.11f)
                close()
            }
        }.build()
        return _ArrowSync20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSync20: ImageVector? = null
