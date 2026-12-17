package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDownUp20: ImageVector
    get() {
        if (_ArrowCircleDownUp20 != null) {
            return _ArrowCircleDownUp20!!
        }
        _ArrowCircleDownUp20 = ImageVector.Builder(
            name = "ArrowCircleDownUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.35f, 13.85f)
                lineTo(9f, 12.21f)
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
                moveTo(15f, 7.8f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(11f, 7.79f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.71f)
                lineToRelative(0.8f, -0.8f)
                verticalLineToRelative(5.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(7.7f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                close()
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-8f, 7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
            }
        }.build()
        return _ArrowCircleDownUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownUp20: ImageVector? = null
