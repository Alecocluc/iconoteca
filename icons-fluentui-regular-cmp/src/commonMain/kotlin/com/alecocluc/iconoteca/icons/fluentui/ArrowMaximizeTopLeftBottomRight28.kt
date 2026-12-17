package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMaximizeTopLeftBottomRight28: ImageVector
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
                moveTo(12.75f, 4f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.37f, 0.06f, 0.65f, 0.37f, 0.65f, 0.75f)
                verticalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                horizontalLineTo(6.56f)
                lineTo(22.5f, 21.44f)
                verticalLineToRelative(-6.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0.1f)
                verticalLineToRelative(8.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                horizontalLineToRelative(-8.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -0.75f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.65f)
                horizontalLineToRelative(6.19f)
                lineTo(5.5f, 6.56f)
                verticalLineToRelative(6.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, -0.1f)
                verticalLineToRelative(-8.1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4.76f, 4f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _ArrowMaximizeTopLeftBottomRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeTopLeftBottomRight28: ImageVector? = null
