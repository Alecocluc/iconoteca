package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleLine24: ImageVector
    get() {
        if (_CircleLine24 != null) {
            return _CircleLine24!!
        }
        _CircleLine24 = ImageVector.Builder(
            name = "CircleLine24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.53f, 11.25f)
                horizontalLineToRelative(16.94f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -16.94f, 0f)
                close()
                moveToRelative(16.94f, 1.5f)
                horizontalLineTo(3.53f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 16.94f, 0f)
                close()
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
            }
        }.build()
        return _CircleLine24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleLine24: ImageVector? = null
