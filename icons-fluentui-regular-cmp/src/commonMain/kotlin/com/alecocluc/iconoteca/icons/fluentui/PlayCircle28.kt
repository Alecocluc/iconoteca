package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlayCircle28: ImageVector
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
                moveTo(12.77f, 9.28f)
                curveToRelative(-1f, -0.6f, -2.27f, 0.12f, -2.27f, 1.29f)
                verticalLineToRelative(6.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.27f, 1.3f)
                lineToRelative(6.5f, -3.87f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.72f)
                lineToRelative(-6.5f, -3.86f)
                close()
                moveTo(2f, 14f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, -21f)
                close()
            }
        }.build()
        return _PlayCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle28: ImageVector? = null
