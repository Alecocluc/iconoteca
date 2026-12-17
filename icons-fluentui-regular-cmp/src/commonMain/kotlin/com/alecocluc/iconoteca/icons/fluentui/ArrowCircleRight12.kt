package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleRight12: ImageVector
    get() {
        if (_ArrowCircleRight12 != null) {
            return _ArrowCircleRight12!!
        }
        _ArrowCircleRight12 = ImageVector.Builder(
            name = "ArrowCircleRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.1f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(7.24f, 5.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.74f)
                lineTo(6.1f, 7.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
                moveTo(11f, 6f)
                arcTo(5f, 5f, 0f, true, false, 1f, 6f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(6f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
            }
        }.build()
        return _ArrowCircleRight12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleRight12: ImageVector? = null
