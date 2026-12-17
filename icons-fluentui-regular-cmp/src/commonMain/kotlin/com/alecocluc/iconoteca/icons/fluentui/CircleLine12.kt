package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleLine12: ImageVector
    get() {
        if (_CircleLine12 != null) {
            return _CircleLine12!!
        }
        _CircleLine12 = ImageVector.Builder(
            name = "CircleLine12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 6f, 1f)
                close()
                moveTo(2f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0.13f, 1f)
                horizontalLineToRelative(7.74f)
                arcToRelative(4f, 4f, 0f, false, true, -7.74f, 0f)
                close()
            }
        }.build()
        return _CircleLine12!!
    }

@Suppress("ObjectPropertyName")
private var _CircleLine12: ImageVector? = null
