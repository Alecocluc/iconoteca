package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MusicNote216: ImageVector
    get() {
        if (_MusicNote216 != null) {
            return _MusicNote216!!
        }
        _MusicNote216 = ImageVector.Builder(
            name = "MusicNote216",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.21f)
                verticalLineToRelative(5.06f)
                arcTo(2f, 2f, 0f, true, false, 13f, 12f)
                verticalLineTo(1.93f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -1.07f, -0.76f)
                lineToRelative(-6.4f, 2.29f)
                arcTo(0.8f, 0.8f, 0f, false, false, 5f, 4.2f)
                verticalLineToRelative(7.06f)
                arcTo(2f, 2f, 0f, true, false, 6f, 13f)
                verticalLineTo(7.35f)
                lineToRelative(6f, -2.14f)
                close()
                moveToRelative(0f, -1.06f)
                lineTo(6f, 6.29f)
                verticalLineTo(4.35f)
                lineToRelative(6f, -2.14f)
                verticalLineToRelative(1.94f)
                close()
                moveTo(11f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(-7f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _MusicNote216!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote216: ImageVector? = null
