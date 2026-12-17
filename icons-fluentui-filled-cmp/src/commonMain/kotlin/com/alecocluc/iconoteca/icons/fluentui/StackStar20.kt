package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackStar20: ImageVector
    get() {
        if (_StackStar20 != null) {
            return _StackStar20!!
        }
        _StackStar20 = ImageVector.Builder(
            name = "StackStar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(4.33f, 2.08f)
                lineToRelative(0.91f, 1.73f)
                lineToRelative(1.8f, 0.22f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, 0.2f, 0.67f)
                lineTo(9.91f, 8.74f)
                lineToRelative(0.45f, 1.93f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, -0.56f, 0.4f)
                lineTo(8f, 10f)
                lineToRelative(-1.8f, 1.08f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, -0.57f, -0.4f)
                lineToRelative(0.45f, -1.93f)
                lineTo(4.77f, 7.7f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, 0.19f, -0.67f)
                lineToRelative(1.8f, -0.22f)
                lineToRelative(0.9f, -1.73f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, 0.67f, 0f)
                close()
                moveTo(4.27f, 14f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(4.27f)
                close()
                moveToRelative(2f, 2f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(11f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(6.27f)
                close()
            }
        }.build()
        return _StackStar20!!
    }

@Suppress("ObjectPropertyName")
private var _StackStar20: ImageVector? = null
