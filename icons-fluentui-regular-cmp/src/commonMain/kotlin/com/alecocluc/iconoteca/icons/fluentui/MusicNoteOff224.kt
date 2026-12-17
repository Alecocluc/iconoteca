package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MusicNoteOff224: ImageVector
    get() {
        if (_MusicNoteOff224 != null) {
            return _MusicNoteOff224!!
        }
        _MusicNoteOff224 = ImageVector.Builder(
            name = "MusicNoteOff224",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 9.56f)
                verticalLineToRelative(6.07f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 1.5f, 2.62f)
                verticalLineToRelative(-7.19f)
                lineToRelative(3.55f, 3.55f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.84f, 4.84f)
                lineToRelative(2.33f, 2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(8.5f, 9.56f)
                close()
                moveToRelative(8.78f, 8.78f)
                arcToRelative(2f, 2f, 0f, false, true, -2.62f, -2.62f)
                lineToRelative(2.62f, 2.62f)
                close()
                moveTo(6.5f, 16.5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(10f, -3.5f)
                lineToRelative(-0.3f, 0.01f)
                lineToRelative(3.79f, 3.8f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, 0.01f, -0.56f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, -0.72f)
                lineToRelative(-10f, 3f)
                curveToRelative(-0.2f, 0.06f, -0.35f, 0.2f, -0.44f, 0.37f)
                lineTo(10f, 6.82f)
                verticalLineTo(6.3f)
                lineToRelative(8.5f, -2.55f)
                verticalLineToRelative(2.43f)
                lineToRelative(-7.02f, 2.1f)
                lineToRelative(1.2f, 1.21f)
                lineToRelative(5.82f, -1.74f)
                verticalLineToRelative(5.87f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -2f, -0.63f)
                close()
            }
        }.build()
        return _MusicNoteOff224!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteOff224: ImageVector? = null
