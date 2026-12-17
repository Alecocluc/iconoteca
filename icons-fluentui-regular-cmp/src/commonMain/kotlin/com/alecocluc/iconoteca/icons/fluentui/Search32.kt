package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Search32: ImageVector
    get() {
        if (_Search32 != null) {
            return _Search32!!
        }
        _Search32 = ImageVector.Builder(
            name = "Search32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.9f, 23.3f)
                arcToRelative(11.5f, 11.5f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(6.4f, 6.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-6.4f, -6.4f)
                close()
                moveToRelative(2.1f, -8.8f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, -19f, 0f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 19f, 0f)
                close()
            }
        }.build()
        return _Search32!!
    }

@Suppress("ObjectPropertyName")
private var _Search32: ImageVector? = null
