package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCircleRight20: ImageVector
    get() {
        if (_ArrowCircleRight20 != null) {
            return _ArrowCircleRight20!!
        }
        _ArrowCircleRight20 = ImageVector.Builder(
            name = "ArrowCircleRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(0.85f, -4.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2.14f, -2.15f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(3f, 3f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                close()
            }
        }.build()
        return _ArrowCircleRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleRight20: ImageVector? = null
