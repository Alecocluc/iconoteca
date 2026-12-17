package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSwap24: ImageVector
    get() {
        if (_ArrowSwap24 != null) {
            return _ArrowSwap24!!
        }
        _ArrowSwap24 = ImageVector.Builder(
            name = "ArrowSwap24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.2f, 2.3f)
                lineToRelative(4f, 3.99f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, 1.32f)
                lineToRelative(-0.1f, 0.09f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.49f, -1.31f)
                lineToRelative(0.08f, -0.1f)
                lineTo(16.1f, 8f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.87f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(16.1f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.09f, -1.31f)
                lineToRelative(0.08f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(4f, 4f)
                lineToRelative(-4f, -4f)
                close()
                moveToRelative(4.3f, 14.58f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, -0.89f, 1f)
                horizontalLineTo(7.91f)
                lineToRelative(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.31f)
                lineToRelative(-0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.5f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineTo(7.9f, 16f)
                horizontalLineTo(18.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(17f)
                verticalLineToRelative(-0.12f)
                close()
            }
        }.build()
        return _ArrowSwap24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSwap24: ImageVector? = null
