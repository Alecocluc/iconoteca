package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlowDot16: ImageVector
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
                moveTo(3.5f, 2.25f)
                curveToRelative(0.55f, 0f, 1.04f, 0.3f, 1.3f, 0.75f)
                horizontalLineToRelative(6.45f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, 5.5f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(6.45f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, -5.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(4.8f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1.3f, -2.25f)
                close()
            }
        }.build()
        return _FlowDot16!!
    }

@Suppress("ObjectPropertyName")
private var _FlowDot16: ImageVector? = null
