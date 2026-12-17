package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleLine24: ImageVector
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
                moveTo(21.97f, 12.75f)
                horizontalLineTo(2.03f)
                arcToRelative(10f, 10f, 0f, false, false, 19.94f, 0f)
                close()
                moveToRelative(0f, -1.5f)
                horizontalLineTo(2.03f)
                arcToRelative(10f, 10f, 0f, false, true, 19.94f, 0f)
                close()
            }
        }.build()
        return _CircleLine24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleLine24: ImageVector? = null
