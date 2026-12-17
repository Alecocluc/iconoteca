package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximizeTopLeftBottomRight24: ImageVector
    get() {
        if (_ArrowMaximizeTopLeftBottomRight24 != null) {
            return _ArrowMaximizeTopLeftBottomRight24!!
        }
        _ArrowMaximizeTopLeftBottomRight24 = ImageVector.Builder(
            name = "ArrowMaximizeTopLeftBottomRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.91f)
                lineTo(18.5f, 17.09f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5.09f)
                lineTo(5.5f, 6.91f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(12f)
                close()
            }
        }.build()
        return _ArrowMaximizeTopLeftBottomRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeTopLeftBottomRight24: ImageVector? = null
