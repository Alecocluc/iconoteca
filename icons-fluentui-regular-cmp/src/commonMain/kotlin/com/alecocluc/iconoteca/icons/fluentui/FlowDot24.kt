package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlowDot24: ImageVector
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
                moveTo(5.5f, 2.25f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.88f, 4f)
                horizontalLineToRelative(9.09f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -0.22f, 8.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, 5.5f)
                horizontalLineToRelative(8.87f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(7.25f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, -8.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0.28f, -5.49f)
                lineToRelative(-0.28f, -0.01f)
                horizontalLineTo(7.88f)
                arcTo(2.5f, 2.5f, 0f, true, true, 5.5f, 2.25f)
                close()
            }
        }.build()
        return _FlowDot24!!
    }

@Suppress("ObjectPropertyName")
private var _FlowDot24: ImageVector? = null
