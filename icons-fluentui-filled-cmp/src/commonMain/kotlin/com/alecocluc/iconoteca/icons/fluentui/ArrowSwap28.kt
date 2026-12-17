package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSwap28: ImageVector
    get() {
        if (_ArrowSwap28 != null) {
            return _ArrowSwap28!!
        }
        _ArrowSwap28 = ImageVector.Builder(
            name = "ArrowSwap28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.3f, 3.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineTo(19.58f, 9f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(13.59f)
                lineToRelative(-3.3f, -3.3f)
                close()
                moveToRelative(-4.6f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineTo(8.42f, 21f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.41f)
                lineToRelative(3.3f, -3.3f)
                close()
            }
        }.build()
        return _ArrowSwap28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSwap28: ImageVector? = null
