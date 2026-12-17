package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMaximizeTopLeftBottomRight16: ImageVector
    get() {
        if (_ArrowMaximizeTopLeftBottomRight16 != null) {
            return _ArrowMaximizeTopLeftBottomRight16!!
        }
        _ArrowMaximizeTopLeftBottomRight16 = ImageVector.Builder(
            name = "ArrowMaximizeTopLeftBottomRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(4.7f)
                lineToRelative(7.3f, 7.3f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4.9f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, 0.6f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.8f)
                lineTo(4f, 4.7f)
                verticalLineToRelative(3.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.6f)
                curveToRelative(0f, -0.33f, 0.27f, -0.6f, 0.6f, -0.6f)
                horizontalLineToRelative(4.9f)
                close()
            }
        }.build()
        return _ArrowMaximizeTopLeftBottomRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeTopLeftBottomRight16: ImageVector? = null
