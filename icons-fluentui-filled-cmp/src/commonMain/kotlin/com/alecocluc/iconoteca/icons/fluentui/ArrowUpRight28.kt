package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpRight28: ImageVector
    get() {
        if (_ArrowUpRight28 != null) {
            return _ArrowUpRight28!!
        }
        _ArrowUpRight28 = ImageVector.Builder(
            name = "ArrowUpRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.3f, 24.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineTo(21.58f, 5f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineTo(4.7f, 24.71f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight28: ImageVector? = null
