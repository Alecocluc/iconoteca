package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookDownRight28: ImageVector
    get() {
        if (_ArrowHookDownRight28 != null) {
            return _ArrowHookDownRight28!!
        }
        _ArrowHookDownRight28 = ImageVector.Builder(
            name = "ArrowHookDownRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.78f, 8.02f)
                arcTo(7.06f, 7.06f, 0f, false, true, 12f, 6f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-7f)
                curveToRelative(-1.76f, 0f, -2.99f, 0.6f, -3.78f, 1.41f)
                arcTo(4.42f, 4.42f, 0f, false, false, 7f, 12.5f)
                curveToRelative(0f, 1.14f, 0.41f, 2.26f, 1.22f, 3.09f)
                curveToRelative(0.8f, 0.81f, 2.02f, 1.41f, 3.78f, 1.41f)
                horizontalLineToRelative(7.59f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                lineToRelative(3.3f, -3.3f)
                horizontalLineTo(12f)
                arcToRelative(7.06f, 7.06f, 0f, false, true, -5.22f, -2.02f)
                arcTo(6.42f, 6.42f, 0f, false, true, 5f, 12.5f)
                curveToRelative(0f, -1.61f, 0.59f, -3.24f, 1.78f, -4.48f)
                close()
            }
        }.build()
        return _ArrowHookDownRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownRight28: ImageVector? = null
