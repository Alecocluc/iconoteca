package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MusicNote224: ImageVector
    get() {
        if (_MusicNote224 != null) {
            return _MusicNote224!!
        }
        _MusicNote224 = ImageVector.Builder(
            name = "MusicNote224",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, -0.72f)
                lineToRelative(-10f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.53f, 0.72f)
                verticalLineToRelative(9.88f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 1.5f, 2.62f)
                verticalLineToRelative(-7.94f)
                lineToRelative(8.5f, -2.55f)
                verticalLineToRelative(5.87f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 1.5f, 2.62f)
                verticalLineTo(2.75f)
                close()
            }
        }.build()
        return _MusicNote224!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote224: ImageVector? = null
