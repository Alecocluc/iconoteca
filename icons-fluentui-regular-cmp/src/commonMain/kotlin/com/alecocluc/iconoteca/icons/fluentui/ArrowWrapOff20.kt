package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowWrapOff20: ImageVector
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
                lineToRelative(1.17f, 1.18f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3.5f, 5f)
                horizontalLineToRelative(0.8f)
                lineToRelative(4f, 4f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(8.3f)
                lineToRelative(1.35f, 1.35f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(13.3f, 14f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(3.3f)
                lineToRelative(4f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 9f)
                horizontalLineToRelative(-2.88f)
                lineToRelative(1f, 1f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineTo(6.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.41f, 15.3f)
                lineTo(16.12f, 14f)
                horizontalLineToRelative(0.17f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.44f, 0.44f)
                close()
            }
        }.build()
        return _ArrowWrapOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWrapOff20: ImageVector? = null
