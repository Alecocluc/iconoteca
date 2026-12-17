package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookUpRight28: ImageVector
    get() {
        if (_ArrowHookUpRight28 != null) {
            return _ArrowHookUpRight28!!
        }
        _ArrowHookUpRight28 = ImageVector.Builder(
            name = "ArrowHookUpRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.78f, 19.98f)
                arcTo(7.06f, 7.06f, 0f, false, false, 12f, 22f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-7f)
                curveToRelative(-1.76f, 0f, -2.99f, -0.6f, -3.78f, -1.41f)
                arcTo(4.42f, 4.42f, 0f, false, true, 7f, 15.5f)
                curveToRelative(0f, -1.14f, 0.41f, -2.26f, 1.22f, -3.09f)
                arcTo(5.07f, 5.07f, 0f, false, true, 12f, 11f)
                horizontalLineToRelative(7.59f)
                lineToRelative(-3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.4f)
                lineTo(19.6f, 9f)
                horizontalLineTo(12f)
                curveToRelative(-2.24f, 0f, -4.01f, 0.78f, -5.22f, 2.02f)
                arcTo(6.42f, 6.42f, 0f, false, false, 5f, 15.5f)
                curveToRelative(0f, 1.61f, 0.59f, 3.24f, 1.78f, 4.48f)
                close()
            }
        }.build()
        return _ArrowHookUpRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpRight28: ImageVector? = null
