package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowHookUpRight24: ImageVector
    get() {
        if (_ArrowHookUpRight24 != null) {
            return _ArrowHookUpRight24!!
        }
        _ArrowHookUpRight24 = ImageVector.Builder(
            name = "ArrowHookUpRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 18f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, -13f)
                horizontalLineToRelative(5.14f)
                lineToRelative(-1.93f, -1.93f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -1.42f)
                lineToRelative(3.53f, 3.53f)
                curveToRelative(0.1f, 0.1f, 0.16f, 0.2f, 0.21f, 0.31f)
                arcToRelative(1f, 1f, 0f, false, true, -0.18f, 1.24f)
                lineToRelative(-0.03f, 0.03f)
                lineToRelative(-3.53f, 3.53f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, -1.41f)
                lineTo(15.59f, 9f)
                horizontalLineTo(10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                close()
            }
        }.build()
        return _ArrowHookUpRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowHookUpRight24: ImageVector? = null
