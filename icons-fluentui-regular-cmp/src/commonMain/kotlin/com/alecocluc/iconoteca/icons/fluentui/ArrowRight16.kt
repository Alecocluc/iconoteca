package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRight16: ImageVector
    get() {
        if (_ArrowRight16 != null) {
            return _ArrowRight16!!
        }
        _ArrowRight16 = ImageVector.Builder(
            name = "ArrowRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(9.7f)
                lineToRelative(-4.03f, 3.63f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.66f, 0.74f)
                lineToRelative(5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.74f)
                lineToRelative(-5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0.74f)
                lineTo(12.2f, 7.5f)
                horizontalLineTo(2.5f)
                close()
            }
        }.build()
        return _ArrowRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight16: ImageVector? = null
