package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlowDot20: ImageVector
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
                moveTo(5f, 2.75f)
                arcTo(2f, 2f, 0f, false, true, 6.85f, 4f)
                horizontalLineToRelative(6.9f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                horizontalLineToRelative(6.9f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-6.9f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -6.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                horizontalLineToRelative(-6.9f)
                arcTo(2f, 2f, 0f, true, true, 5f, 2.75f)
                close()
            }
        }.build()
        return _FlowDot20!!
    }

@Suppress("ObjectPropertyName")
private var _FlowDot20: ImageVector? = null
