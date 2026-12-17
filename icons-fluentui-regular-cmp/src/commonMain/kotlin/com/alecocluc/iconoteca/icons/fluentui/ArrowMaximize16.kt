package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMaximize16: ImageVector
    get() {
        if (_ArrowMaximize16 != null) {
            return _ArrowMaximize16!!
        }
        _ArrowMaximize16 = ImageVector.Builder(
            name = "ArrowMaximize16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.4f, 3f)
                curveToRelative(0.33f, 0f, 0.6f, 0.27f, 0.6f, 0.6f)
                verticalLineToRelative(4.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.7f)
                lineTo(4.7f, 12f)
                horizontalLineToRelative(3.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(3.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, -0.6f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3.8f)
                lineTo(11.3f, 4f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4.9f)
                close()
            }
        }.build()
        return _ArrowMaximize16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximize16: ImageVector? = null
