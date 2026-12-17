package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCircleDown16: ImageVector
    get() {
        if (_ArrowCircleDown16 != null) {
            return _ArrowCircleDown16!!
        }
        _ArrowCircleDown16 = ImageVector.Builder(
            name = "ArrowCircleDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, true, false, 14f, 0f)
                arcTo(7f, 7f, 0f, false, false, 1f, 8f)
                close()
                moveToRelative(6.8f, 3.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, -0.1f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                lineTo(7.5f, 9.79f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4.8f)
                lineToRelative(1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.54f, 0.11f)
                close()
            }
        }.build()
        return _ArrowCircleDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDown16: ImageVector? = null
