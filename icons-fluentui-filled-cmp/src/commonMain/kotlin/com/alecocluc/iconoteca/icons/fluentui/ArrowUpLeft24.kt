package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpLeft24: ImageVector
    get() {
        if (_ArrowUpLeft24 != null) {
            return _ArrowUpLeft24!!
        }
        _ArrowUpLeft24 = ImageVector.Builder(
            name = "ArrowUpLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.41f)
                lineToRelative(14.3f, 14.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(5f, 6.42f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _ArrowUpLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpLeft24: ImageVector? = null
