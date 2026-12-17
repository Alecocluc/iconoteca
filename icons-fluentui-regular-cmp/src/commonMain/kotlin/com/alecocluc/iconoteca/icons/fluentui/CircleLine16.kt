package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleLine16: ImageVector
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
                moveTo(14f, 8f)
                arcTo(6f, 6f, 0f, true, true, 2f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-1.02f, 0.5f)
                horizontalLineTo(3.02f)
                arcToRelative(5f, 5f, 0f, false, false, 9.96f, 0f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(5f, 5f, 0f, false, false, -9.96f, 0f)
                horizontalLineToRelative(9.96f)
                close()
            }
        }.build()
        return _CircleLine16!!
    }

@Suppress("ObjectPropertyName")
private var _CircleLine16: ImageVector? = null
