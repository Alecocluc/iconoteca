package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlayCircle28: ImageVector
    get() {
        if (_PlayCircle28 != null) {
            return _PlayCircle28!!
        }
        _PlayCircle28 = ImageVector.Builder(
            name = "PlayCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-1.23f, 7.28f)
                lineToRelative(6.5f, 3.86f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.72f)
                lineToRelative(-6.5f, 3.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.27f, -1.29f)
                verticalLineToRelative(-6.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.27f, -1.3f)
                close()
            }
        }.build()
        return _PlayCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle28: ImageVector? = null
