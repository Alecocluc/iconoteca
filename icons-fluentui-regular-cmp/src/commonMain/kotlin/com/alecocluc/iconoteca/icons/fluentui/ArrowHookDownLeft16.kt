package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookDownLeft16: ImageVector
    get() {
        if (_ArrowHookDownLeft16 != null) {
            return _ArrowHookDownLeft16!!
        }
        _ArrowHookDownLeft16 = ImageVector.Builder(
            name = "ArrowHookDownLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, 2.62f, 1.1f)
                curveToRelative(0.6f, 0.67f, 0.88f, 1.54f, 0.88f, 2.4f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -0.88f, 2.4f)
                arcTo(3.4f, 3.4f, 0f, false, true, 8.5f, 11f)
                horizontalLineTo(4.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(4.71f, 10f)
                horizontalLineTo(8.5f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, 1.88f, -0.77f)
                curveToRelative(0.4f, -0.46f, 0.62f, -1.09f, 0.62f, -1.73f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -0.62f, -1.73f)
                arcTo(2.4f, 2.4f, 0f, false, false, 8.5f, 5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ArrowHookDownLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownLeft16: ImageVector? = null
