package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowWrapOff20: ImageVector
    get() {
        if (_ArrowWrapOff20 != null) {
            return _ArrowWrapOff20!!
        }
        _ArrowWrapOff20 = ImageVector.Builder(
            name = "ArrowWrapOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.98f, 0.98f)
                arcTo(0.75f, 0.75f, 0f, false, false, 3.75f, 5f)
                horizontalLineToRelative(0.54f)
                lineToRelative(3.5f, 3.5f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                horizontalLineToRelative(8.04f)
                lineToRelative(0.71f, 0.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.8f, 0.8f)
                lineToRelative(1.35f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(12.8f, 13.5f)
                horizontalLineTo(6.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                horizontalLineToRelative(3.04f)
                lineToRelative(3.5f, 3.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 8.5f)
                horizontalLineToRelative(-3.13f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(1.63f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                horizontalLineTo(5.62f)
                lineTo(7.12f, 5f)
                horizontalLineToRelative(6.63f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.34f, 15.22f)
                lineToRelative(-2.33f, -2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.27f, -0.67f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-0.44f, 0.44f)
                close()
            }
        }.build()
        return _ArrowWrapOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrapOff20: ImageVector? = null
