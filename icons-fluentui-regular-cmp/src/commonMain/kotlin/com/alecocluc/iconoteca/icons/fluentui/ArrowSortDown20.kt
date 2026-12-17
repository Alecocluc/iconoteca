package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSortDown20: ImageVector
    get() {
        if (_ArrowSortDown20 != null) {
            return _ArrowSortDown20!!
        }
        _ArrowSortDown20 = ImageVector.Builder(
            name = "ArrowSortDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10f, 15.29f)
                lineToRelative(2.65f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(9.9f, 16.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, 0.03f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.71f, -0.7f)
                lineTo(9f, 15.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(11.79f)
                close()
            }
        }.build()
        return _ArrowSortDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortDown20: ImageVector? = null
