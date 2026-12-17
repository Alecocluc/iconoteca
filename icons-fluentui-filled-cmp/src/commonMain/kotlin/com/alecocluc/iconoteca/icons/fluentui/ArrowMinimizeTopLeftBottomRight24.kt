package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMinimizeTopLeftBottomRight24: ImageVector
    get() {
        if (_ArrowMinimizeTopLeftBottomRight24 != null) {
            return _ArrowMinimizeTopLeftBottomRight24!!
        }
        _ArrowMinimizeTopLeftBottomRight24 = ImageVector.Builder(
            name = "ArrowMinimizeTopLeftBottomRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 12.5f)
                lineToRelative(0.12f, 0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, 2f)
                horizontalLineToRelative(-5.08f)
                lineToRelative(5.78f, 5.78f)
                lineToRelative(0.09f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.09f, 1.32f)
                lineToRelative(-0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.31f, -0.08f)
                lineToRelative(-5.8f, -5.8f)
                verticalLineToRelative(5.21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, -0.11f)
                verticalLineToRelative(-7.5f)
                lineToRelative(0.01f, -0.12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -0.89f)
                horizontalLineTo(21f)
                close()
                moveTo(10.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7.62f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.88f)
                horizontalLineTo(2.88f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, -2f)
                horizontalLineToRelative(5.09f)
                lineToRelative(-5.8f, -5.8f)
                lineToRelative(-0.08f, -0.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, -1.32f)
                lineToRelative(0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.31f, 0.08f)
                lineToRelative(5.8f, 5.8f)
                verticalLineTo(2.89f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -0.9f)
                close()
            }
        }.build()
        return _ArrowMinimizeTopLeftBottomRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimizeTopLeftBottomRight24: ImageVector? = null
