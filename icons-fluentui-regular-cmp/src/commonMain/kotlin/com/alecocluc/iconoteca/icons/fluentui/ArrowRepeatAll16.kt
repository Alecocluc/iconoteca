package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRepeatAll16: ImageVector
    get() {
        if (_ArrowRepeatAll16 != null) {
            return _ArrowRepeatAll16!!
        }
        _ArrowRepeatAll16 = ImageVector.Builder(
            name = "ArrowRepeatAll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.9f, 5.24f)
                arcToRelative(3.99f, 3.99f, 0f, false, true, -2.7f, 6.75f)
                lineTo(10f, 12f)
                horizontalLineTo(6.7f)
                lineToRelative(1.16f, 1.15f)
                curveToRelative(0.17f, 0.17f, 0.19f, 0.44f, 0.05f, 0.64f)
                lineToRelative(-0.05f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, 0.05f)
                lineToRelative(-0.07f, -0.05f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.64f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, 0.63f)
                lineToRelative(-0.05f, 0.07f)
                lineTo(6.7f, 11f)
                horizontalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -2.82f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -0.87f, -2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.69f, -0.72f)
                lineToRelative(0.07f, 0.06f)
                close()
                moveTo(8.77f, 2.09f)
                lineToRelative(0.07f, 0.05f)
                lineToRelative(2f, 2f)
                lineToRelative(0.06f, 0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.56f)
                lineToRelative(-0.05f, 0.07f)
                lineToRelative(-2f, 2f)
                lineToRelative(-0.08f, 0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.56f, 0f)
                lineToRelative(-0.07f, -0.05f)
                lineToRelative(-0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.57f)
                lineToRelative(0.06f, -0.07f)
                lineTo(9.29f, 5f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 2.82f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.82f, 0.33f, 1.56f, 0.86f, 2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                arcTo(4f, 4f, 0f, false, true, 5.8f, 4f)
                horizontalLineToRelative(3.5f)
                lineTo(8.14f, 2.85f)
                lineToRelative(-0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                close()
            }
        }.build()
        return _ArrowRepeatAll16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll16: ImageVector? = null
