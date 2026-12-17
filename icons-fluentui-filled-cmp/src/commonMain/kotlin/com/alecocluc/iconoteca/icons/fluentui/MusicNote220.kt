package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MusicNote220: ImageVector
    get() {
        if (_MusicNote220 != null) {
            return _MusicNote220!!
        }
        _MusicNote220 = ImageVector.Builder(
            name = "MusicNote220",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.99f, 3.02f)
                arcToRelative(1f, 1f, 0f, false, false, -1.29f, -0.8f)
                lineToRelative(-7f, 2.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.7f, 0.95f)
                verticalLineToRelative(8.13f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 2f)
                verticalLineTo(8.37f)
                lineToRelative(7f, -2.19f)
                verticalLineToRelative(5.32f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 2f)
                verticalLineTo(3.18f)
                lineToRelative(-0.01f, -0.16f)
                close()
            }
        }.build()
        return _MusicNote220!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote220: ImageVector? = null
