package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSortUp20: ImageVector
    get() {
        if (_ArrowSortUp20 != null) {
            return _ArrowSortUp20!!
        }
        _ArrowSortUp20 = ImageVector.Builder(
            name = "ArrowSortUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.71f)
                lineTo(6.35f, 7.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(9.1f, 3.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.74f, -0.03f)
                horizontalLineToRelative(0.01f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.71f, 0.7f)
                lineTo(10f, 4.71f)
                verticalLineTo(16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.71f)
                close()
            }
        }.build()
        return _ArrowSortUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortUp20: ImageVector? = null
