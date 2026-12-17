package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCircleRight16: ImageVector
    get() {
        if (_ArrowCircleRight16 != null) {
            return _ArrowCircleRight16!!
        }
        _ArrowCircleRight16 = ImageVector.Builder(
            name = "ArrowCircleRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 15f)
                arcTo(7f, 7f, 0f, true, false, 8f, 1f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(3.46f, -6.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, 0.15f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.7f)
                lineTo(9.79f, 8.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4.8f)
                lineTo(8.14f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.11f, 0.54f)
                close()
            }
        }.build()
        return _ArrowCircleRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleRight16: ImageVector? = null
