package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleLine20: ImageVector
    get() {
        if (_CircleLine20 != null) {
            return _CircleLine20!!
        }
        _CircleLine20 = ImageVector.Builder(
            name = "CircleLine20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.98f, 10.5f)
                horizontalLineTo(2.02f)
                arcToRelative(8f, 8f, 0f, false, false, 15.96f, 0f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineTo(2.02f)
                arcToRelative(8f, 8f, 0f, false, true, 15.96f, 0f)
                close()
            }
        }.build()
        return _CircleLine20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleLine20: ImageVector? = null
