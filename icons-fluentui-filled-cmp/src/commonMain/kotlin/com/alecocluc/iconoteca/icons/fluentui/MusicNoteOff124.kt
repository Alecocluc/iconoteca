package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MusicNoteOff124: ImageVector
    get() {
        if (_MusicNoteOff124 != null) {
            return _MusicNoteOff124!!
        }
        _MusicNoteOff124 = ImageVector.Builder(
            name = "MusicNoteOff124",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 13.06f)
                lineToRelative(8.72f, 8.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(8.28f, 8.28f)
                verticalLineToRelative(3.32f)
                arcToRelative(4f, 4f, 0f, true, false, 1.5f, 3.37f)
                verticalLineToRelative(-5.19f)
                close()
                moveToRelative(6.99f, -1.6f)
                lineToRelative(-6.97f, -2.62f)
                lineToRelative(-1.52f, -1.52f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.01f, -0.7f)
                lineToRelative(6.38f, 2.39f)
                arcTo(3.25f, 3.25f, 0f, false, true, 20f, 7.48f)
                verticalLineToRelative(3.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.01f, 0.7f)
                close()
            }
        }.build()
        return _MusicNoteOff124!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteOff124: ImageVector? = null
