package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximizeTopLeftBottomRight16: ImageVector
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
                moveTo(8.25f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.06f)
                lineTo(12f, 10.94f)
                verticalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.19f)
                lineTo(4f, 5.06f)
                verticalLineToRelative(3.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _ArrowMaximizeTopLeftBottomRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeTopLeftBottomRight16: ImageVector? = null
