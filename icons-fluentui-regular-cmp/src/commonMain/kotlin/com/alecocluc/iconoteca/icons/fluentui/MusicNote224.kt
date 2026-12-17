package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MusicNote224: ImageVector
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
                moveTo(19.7f, 2.15f)
                curveToRelative(0.19f, 0.14f, 0.3f, 0.36f, 0.3f, 0.6f)
                verticalLineTo(16.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.5f, -2.87f)
                verticalLineTo(7.76f)
                lineTo(10f, 10.3f)
                verticalLineToRelative(8.19f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.5f, -2.87f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.33f, 0.22f, -0.62f, 0.53f, -0.72f)
                lineToRelative(10f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.67f, 0.12f)
                close()
                moveTo(10f, 8.75f)
                lineToRelative(8.5f, -2.56f)
                verticalLineTo(3.76f)
                lineTo(10f, 6.3f)
                verticalLineToRelative(2.43f)
                close()
                moveTo(6.5f, 16.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _MusicNote224!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote224: ImageVector? = null
