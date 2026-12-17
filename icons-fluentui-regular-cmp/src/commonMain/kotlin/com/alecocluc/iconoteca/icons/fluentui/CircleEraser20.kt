package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleEraser20: ImageVector
    get() {
        if (_CircleEraser20 != null) {
            return _CircleEraser20!!
        }
        _CircleEraser20 = ImageVector.Builder(
            name = "CircleEraser20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.73f, 17.17f)
                curveToRelative(-0.1f, -0.1f, -0.2f, -0.22f, -0.29f, -0.35f)
                arcTo(7f, 7f, 0f, false, true, 10f, 3f)
                arcToRelative(7f, 7f, 0f, false, true, 6.82f, 5.44f)
                curveToRelative(0.13f, 0.09f, 0.24f, 0.18f, 0.35f, 0.3f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(8f, 8f, 0f, true, false, -8.43f, 8.44f)
                lineToRelative(-0.8f, -0.8f)
                close()
                moveToRelative(0.7f, -0.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.13f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.13f, 0f)
                lineToRelative(2.1f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineTo(14.22f, 18f)
                horizontalLineToRelative(2.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.12f, -0.44f)
                lineToRelative(-2.1f, -2.1f)
                close()
                moveToRelative(5.62f, -6.32f)
                lineToRelative(-3.6f, 3.6f)
                lineToRelative(2.8f, 2.8f)
                lineToRelative(3.6f, -3.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.71f)
                lineToRelative(-2.1f, -2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
                moveToRelative(-1.5f, 7.1f)
                lineToRelative(-2.8f, -2.8f)
                lineToRelative(-0.6f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.71f)
                lineToRelative(2.1f, 2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0f)
                lineToRelative(0.6f, -0.6f)
                close()
            }
        }.build()
        return _CircleEraser20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleEraser20: ImageVector? = null
