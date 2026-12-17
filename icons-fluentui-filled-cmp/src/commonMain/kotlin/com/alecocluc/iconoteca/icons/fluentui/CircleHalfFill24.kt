package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleHalfFill24: ImageVector
    get() {
        if (_CircleHalfFill24 != null) {
            return _CircleHalfFill24!!
        }
        _CircleHalfFill24 = ImageVector.Builder(
            name = "CircleHalfFill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                horizontalLineTo(4f)
                close()
                moveToRelative(8f, -10f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
            }
        }.build()
        return _CircleHalfFill24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfFill24: ImageVector? = null
