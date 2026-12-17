package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDownDouble20: ImageVector
    get() {
        if (_ArrowCircleDownDouble20 != null) {
            return _ArrowCircleDownDouble20!!
        }
        _ArrowCircleDownDouble20 = ImageVector.Builder(
            name = "ArrowCircleDownDouble20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 12.2f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(5f, 12.21f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                lineToRelative(0.8f, 0.8f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(5.8f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
                moveToRelative(1f, 5.8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(7f, -8f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-3.65f, 3.85f)
                lineTo(15f, 12.21f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.71f)
                lineToRelative(-0.8f, 0.8f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(5.8f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.65f, 1.65f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleDownDouble20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownDouble20: ImageVector? = null
