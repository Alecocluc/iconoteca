package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Search28: ImageVector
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
                moveTo(18.67f, 19.73f)
                arcToRelative(9.5f, 9.5f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(6.05f, 6.05f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-6.05f, -6.05f)
                close()
                moveToRelative(1.83f, -7.23f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
            }
        }.build()
        return _Search28!!
    }

@Suppress("ObjectPropertyName")
private var _Search28: ImageVector? = null
