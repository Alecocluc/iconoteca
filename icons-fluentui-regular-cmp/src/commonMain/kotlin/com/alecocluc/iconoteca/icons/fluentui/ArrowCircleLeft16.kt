package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleLeft16: ImageVector
    get() {
        if (_ArrowCircleLeft16 != null) {
            return _ArrowCircleLeft16!!
        }
        _ArrowCircleLeft16 = ImageVector.Builder(
            name = "ArrowCircleLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.15f, 10.85f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(6.21f, 7.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.2f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                close()
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, true, false, 14f, 0f)
                arcTo(7f, 7f, 0f, false, false, 1f, 8f)
                close()
                moveToRelative(7f, 6f)
                arcTo(6f, 6f, 0f, true, true, 8f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
            }
        }.build()
        return _ArrowCircleLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleLeft16: ImageVector? = null
