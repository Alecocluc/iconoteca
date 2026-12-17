package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowHookDownRight20: ImageVector
    get() {
        if (_ArrowHookDownRight20 != null) {
            return _ArrowHookDownRight20!!
        }
        _ArrowHookDownRight20 = ImageVector.Builder(
            name = "ArrowHookDownRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                horizontalLineToRelative(5.3f)
                lineToRelative(-2.7f, -2.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(3.54f, 3.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.13f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.25f)
                lineTo(12.3f, 17.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.7f)
                lineToRelative(2.7f, -2.71f)
                horizontalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                close()
            }
        }.build()
        return _ArrowHookDownRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownRight20: ImageVector? = null
