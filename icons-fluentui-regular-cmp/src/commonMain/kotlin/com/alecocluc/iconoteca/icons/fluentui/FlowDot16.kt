package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlowDot16: ImageVector
    get() {
        if (_FlowDot16 != null) {
            return _FlowDot16!!
        }
        _FlowDot16 = ImageVector.Builder(
            name = "FlowDot16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(6.59f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-7f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                horizontalLineToRelative(6.59f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(4.91f)
                arcTo(1.5f, 1.5f, 0f, true, true, 3.5f, 2f)
                close()
            }
        }.build()
        return _FlowDot16!!
    }

@Suppress("ObjectPropertyName")
private var _FlowDot16: ImageVector? = null
