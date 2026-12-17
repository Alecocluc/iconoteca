package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximizeTopLeftBottomRight28: ImageVector
    get() {
        if (_ArrowMaximizeTopLeftBottomRight28 != null) {
            return _ArrowMaximizeTopLeftBottomRight28!!
        }
        _ArrowMaximizeTopLeftBottomRight28 = ImageVector.Builder(
            name = "ArrowMaximizeTopLeftBottomRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.91f)
                lineTo(22.5f, 21.09f)
                verticalLineTo(15.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5.59f)
                lineTo(5.5f, 6.91f)
                verticalLineToRelative(5.59f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _ArrowMaximizeTopLeftBottomRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeTopLeftBottomRight28: ImageVector? = null
