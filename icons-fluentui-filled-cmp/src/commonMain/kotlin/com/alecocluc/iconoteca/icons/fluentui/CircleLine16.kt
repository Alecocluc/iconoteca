package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleLine16: ImageVector
    get() {
        if (_CircleLine16 != null) {
            return _CircleLine16!!
        }
        _CircleLine16 = ImageVector.Builder(
            name = "CircleLine16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.98f, 8.5f)
                arcToRelative(6f, 6f, 0f, false, true, -11.96f, 0f)
                horizontalLineToRelative(11.96f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineTo(2.02f)
                arcToRelative(6f, 6f, 0f, false, true, 11.96f, 0f)
                close()
            }
        }.build()
        return _CircleLine16!!
    }

@Suppress("ObjectPropertyName")
private var _CircleLine16: ImageVector? = null
