package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForward20: ImageVector
    get() {
        if (_ArrowForward20 != null) {
            return _ArrowForward20!!
        }
        _ArrowForward20 = ImageVector.Builder(
            name = "ArrowForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.65f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(16.29f, 8f)
                horizontalLineTo(9.5f)
                arcTo(7.5f, 7.5f, 0f, false, false, 2f, 15.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcTo(6.5f, 6.5f, 0f, false, true, 9.5f, 9f)
                horizontalLineToRelative(6.8f)
                lineToRelative(-3.65f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowForward20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward20: ImageVector? = null
