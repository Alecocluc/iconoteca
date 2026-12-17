package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMaximizeTopLeftBottomRight20: ImageVector
    get() {
        if (_ArrowMaximizeTopLeftBottomRight20 != null) {
            return _ArrowMaximizeTopLeftBottomRight20!!
        }
        _ArrowMaximizeTopLeftBottomRight20 = ImageVector.Builder(
            name = "ArrowMaximizeTopLeftBottomRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5.7f)
                lineToRelative(9.3f, 9.3f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4.8f)
                lineTo(5f, 5.7f)
                verticalLineToRelative(4.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _ArrowMaximizeTopLeftBottomRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeTopLeftBottomRight20: ImageVector? = null
