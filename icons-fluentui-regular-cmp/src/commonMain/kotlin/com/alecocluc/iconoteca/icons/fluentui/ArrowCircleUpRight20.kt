package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleUpRight20: ImageVector
    get() {
        if (_ArrowCircleUpRight20 != null) {
            return _ArrowCircleUpRight20!!
        }
        _ArrowCircleUpRight20 = ImageVector.Builder(
            name = "ArrowCircleUpRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.85f, 7.14f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12.5f, 7f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.8f)
                lineToRelative(-4.15f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(12f, 8.71f)
                verticalLineToRelative(3.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, -0.35f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(7f, 8f)
                arcToRelative(7f, 7f, 0f, true, false, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, false, 14f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleUpRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUpRight20: ImageVector? = null
