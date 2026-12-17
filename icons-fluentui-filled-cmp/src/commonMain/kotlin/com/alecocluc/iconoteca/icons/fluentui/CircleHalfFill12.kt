package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleHalfFill12: ImageVector
    get() {
        if (_CircleHalfFill12 != null) {
            return _CircleHalfFill12!!
        }
        _CircleHalfFill12 = ImageVector.Builder(
            name = "CircleHalfFill12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 6f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 1f, 6f)
                close()
                moveToRelative(1.5f, 0f)
                horizontalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                close()
            }
        }.build()
        return _CircleHalfFill12!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfFill12: ImageVector? = null
