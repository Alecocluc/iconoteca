package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Search28: ImageVector
    get() {
        if (_Search28 != null) {
            return _Search28!!
        }
        _Search28 = ImageVector.Builder(
            name = "Search28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.47f, 19.89f)
                arcToRelative(9.5f, 9.5f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(5.83f, 5.81f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-5.82f, -5.82f)
                close()
                moveTo(20f, 12.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 15f, 0f)
                close()
            }
        }.build()
        return _Search28!!
    }

@Suppress("ObjectPropertyName")
private var _Search28: ImageVector? = null
