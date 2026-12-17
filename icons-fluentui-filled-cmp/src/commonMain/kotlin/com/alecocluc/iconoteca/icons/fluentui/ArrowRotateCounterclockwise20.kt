package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRotateCounterclockwise20: ImageVector
    get() {
        if (_ArrowRotateCounterclockwise20 != null) {
            return _ArrowRotateCounterclockwise20!!
        }
        _ArrowRotateCounterclockwise20 = ImageVector.Builder(
            name = "ArrowRotateCounterclockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 6.5f, 6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, -12.66f, 6.5f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.23f)
                arcTo(6.5f, 6.5f, 0f, false, true, 10f, 3.5f)
                close()
                moveTo(7.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
                moveTo(9f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _ArrowRotateCounterclockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRotateCounterclockwise20: ImageVector? = null
