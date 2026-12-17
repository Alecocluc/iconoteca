package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlowDot20: ImageVector
    get() {
        if (_FlowDot20 != null) {
            return _FlowDot20!!
        }
        _FlowDot20 = ImageVector.Builder(
            name = "FlowDot20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2.5f)
                arcTo(2f, 2f, 0f, false, true, 6.93f, 4f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(7.07f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineTo(6.93f)
                arcTo(2f, 2f, 0f, true, true, 5f, 2.5f)
                close()
            }
        }.build()
        return _FlowDot20!!
    }

@Suppress("ObjectPropertyName")
private var _FlowDot20: ImageVector? = null
