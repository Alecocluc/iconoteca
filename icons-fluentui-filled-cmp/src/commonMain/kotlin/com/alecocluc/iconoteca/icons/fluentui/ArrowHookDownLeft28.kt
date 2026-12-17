package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookDownLeft28: ImageVector
    get() {
        if (_ArrowHookDownLeft28 != null) {
            return _ArrowHookDownLeft28!!
        }
        _ArrowHookDownLeft28 = ImageVector.Builder(
            name = "ArrowHookDownLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.22f, 8.02f)
                arcTo(7.06f, 7.06f, 0f, false, false, 16f, 6f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(1.76f, 0f, 2.99f, 0.6f, 3.78f, 1.41f)
                curveToRelative(0.8f, 0.83f, 1.22f, 1.95f, 1.22f, 3.09f)
                reflectiveCurveToRelative(-0.41f, 2.26f, -1.22f, 3.09f)
                arcTo(5.07f, 5.07f, 0f, false, true, 16f, 17f)
                horizontalLineTo(8.41f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, -1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineTo(8.4f, 19f)
                horizontalLineTo(16f)
                curveToRelative(2.24f, 0f, 4.01f, -0.78f, 5.22f, -2.02f)
                arcTo(6.42f, 6.42f, 0f, false, false, 23f, 12.5f)
                curveToRelative(0f, -1.61f, -0.59f, -3.24f, -1.78f, -4.48f)
                close()
            }
        }.build()
        return _ArrowHookDownLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookDownLeft28: ImageVector? = null
