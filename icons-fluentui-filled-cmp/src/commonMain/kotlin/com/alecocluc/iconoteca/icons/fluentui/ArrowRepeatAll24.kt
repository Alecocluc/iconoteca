package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRepeatAll24: ImageVector
    get() {
        if (_ArrowRepeatAll24 != null) {
            return _ArrowRepeatAll24!!
        }
        _ArrowRepeatAll24 = ImageVector.Builder(
            name = "ArrowRepeatAll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.71f, 2.29f)
                lineToRelative(-0.08f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, -1.33f, 0.08f)
                lineToRelative(-0.08f, 0.09f)
                arcToRelative(1f, 1f, 0f, false, false, 0.08f, 1.32f)
                lineTo(14.6f, 5f)
                horizontalLineTo(8.76f)
                arcToRelative(7f, 7f, 0f, false, false, -5.57f, 10.9f)
                arcToRelative(1f, 1f, 0f, false, false, 1.63f, -1.17f)
                lineToRelative(-0.14f, -0.22f)
                arcTo(5f, 5f, 0f, false, true, 9f, 7f)
                horizontalLineToRelative(5.6f)
                lineToRelative(-1.3f, 1.3f)
                lineToRelative(-0.08f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.5f, 1.33f)
                lineToRelative(3f, -3f)
                lineToRelative(0.08f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.08f, -1.32f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(6.08f, 5.77f)
                arcToRelative(1f, 1f, 0f, false, false, -1.62f, 1.18f)
                arcTo(5f, 5f, 0f, false, true, 15f, 16.99f)
                horizontalLineTo(9.41f)
                lineToRelative(1.3f, -1.3f)
                lineToRelative(0.08f, -0.09f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.23f)
                lineToRelative(-0.08f, -0.09f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, -1.23f, 0f)
                lineToRelative(-0.09f, 0.08f)
                lineToRelative(-3f, 3f)
                lineToRelative(-0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.23f)
                lineToRelative(0.08f, 0.09f)
                lineToRelative(3f, 3f)
                lineToRelative(0.1f, 0.09f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.41f)
                lineToRelative(-0.08f, -0.09f)
                lineToRelative(-1.3f, -1.3f)
                horizontalLineToRelative(5.83f)
                arcTo(7f, 7f, 0f, false, false, 20.8f, 8.05f)
                close()
            }
        }.build()
        return _ArrowRepeatAll24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll24: ImageVector? = null
