package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlowDot24: ImageVector
    get() {
        if (_FlowDot24 != null) {
            return _FlowDot24!!
        }
        _FlowDot24 = ImageVector.Builder(
            name = "FlowDot24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2.5f)
                curveToRelative(1.02f, 0f, 1.9f, 0.62f, 2.29f, 1.5f)
                horizontalLineToRelative(8.71f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                horizontalLineToRelative(-9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(8.71f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(7.79f)
                arcTo(2.5f, 2.5f, 0f, true, true, 5.5f, 2.5f)
                close()
            }
        }.build()
        return _FlowDot24!!
    }

@Suppress("ObjectPropertyName")
private var _FlowDot24: ImageVector? = null
