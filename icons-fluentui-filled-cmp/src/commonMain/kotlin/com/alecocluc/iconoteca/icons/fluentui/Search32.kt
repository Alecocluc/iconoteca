package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Search32: ImageVector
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
                moveTo(21.7f, 23.47f)
                arcToRelative(11.5f, 11.5f, 0f, true, true, 1.77f, -1.77f)
                lineToRelative(6.17f, 6.17f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, 1.76f)
                lineToRelative(-6.17f, -6.16f)
                close()
                moveToRelative(1.8f, -8.97f)
                arcToRelative(9f, 9f, 0f, true, false, -18f, 0f)
                arcToRelative(9f, 9f, 0f, false, false, 18f, 0f)
                close()
            }
        }.build()
        return _Search32!!
    }

@Suppress("ObjectPropertyName")
private var _Search32: ImageVector? = null
