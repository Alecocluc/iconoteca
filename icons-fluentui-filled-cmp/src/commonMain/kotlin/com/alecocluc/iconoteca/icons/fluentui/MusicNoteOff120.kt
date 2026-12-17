package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MusicNoteOff120: ImageVector
    get() {
        if (_MusicNoteOff120 != null) {
            return _MusicNoteOff120!!
        }
        _MusicNoteOff120 = ImageVector.Builder(
            name = "MusicNoteOff120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(7.35f, 7.36f)
                verticalLineToRelative(2.2f)
                arcTo(3.24f, 3.24f, 0f, false, false, 4f, 14.74f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 6.5f, -0.25f)
                verticalLineToRelative(-3.3f)
                lineToRelative(6.65f, 6.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(7.65f, 5.03f)
                verticalLineToRelative(1.2f)
                lineToRelative(-1f, -1f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, -0.48f)
                lineToRelative(5.09f, 1.57f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.98f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.65f, 0.48f)
                lineToRelative(-5.85f, -1.8f)
                close()
            }
        }.build()
        return _MusicNoteOff120!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteOff120: ImageVector? = null
