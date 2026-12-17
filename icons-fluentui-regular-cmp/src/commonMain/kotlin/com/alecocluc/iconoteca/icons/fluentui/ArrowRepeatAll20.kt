package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRepeatAll20: ImageVector
    get() {
        if (_ArrowRepeatAll20 != null) {
            return _ArrowRepeatAll20!!
        }
        _ArrowRepeatAll20 = ImageVector.Builder(
            name = "ArrowRepeatAll20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 6.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.3f, 0.1f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(0.01f, 0.02f)
                arcTo(5f, 5f, 0f, false, true, 13.22f, 15f)
                lineTo(13f, 15f)
                horizontalLineTo(6.7f)
                lineToRelative(1.65f, 1.65f)
                curveToRelative(0.18f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineTo(6.72f, 14f)
                horizontalLineToRelative(0.14f)
                lineTo(7f, 14f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 3.11f, -6.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.39f, -0.81f)
                close()
                moveToRelative(-4.85f, -4.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                lineToRelative(2.5f, 2.5f)
                lineToRelative(0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.56f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-2.5f, 2.5f)
                lineToRelative(-0.07f, 0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.56f, 0f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.56f)
                lineToRelative(0.06f, -0.07f)
                lineTo(13.28f, 6f)
                horizontalLineToRelative(-0.14f)
                lineTo(13f, 6f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, false, -3.1f, 6.52f)
                curveToRelative(0.06f, 0.09f, 0.1f, 0.2f, 0.1f, 0.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, 0.3f)
                arcTo(4.99f, 4.99f, 0f, false, true, 6.77f, 5f)
                horizontalLineToRelative(6.52f)
                lineToRelative(-1.65f, -1.65f)
                lineToRelative(-0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, -0.63f)
                close()
            }
        }.build()
        return _ArrowRepeatAll20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll20: ImageVector? = null
