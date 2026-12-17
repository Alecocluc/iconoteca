package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpLeft20: ImageVector
    get() {
        if (_ArrowUpLeft20 != null) {
            return _ArrowUpLeft20!!
        }
        _ArrowUpLeft20 = ImageVector.Builder(
            name = "ArrowUpLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4.7f)
                lineToRelative(12.15f, 12.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(4.71f, 4f)
                horizontalLineToRelative(6.79f)
                close()
            }
        }.build()
        return _ArrowUpLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpLeft20: ImageVector? = null
