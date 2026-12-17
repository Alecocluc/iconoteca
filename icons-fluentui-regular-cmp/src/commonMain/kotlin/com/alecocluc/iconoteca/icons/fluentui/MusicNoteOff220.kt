package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MusicNoteOff220: ImageVector
    get() {
        if (_MusicNoteOff220 != null) {
            return _MusicNoteOff220!!
        }
        _MusicNoteOff220 = ImageVector.Builder(
            name = "MusicNoteOff220",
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
                lineTo(7f, 7.71f)
                verticalLineToRelative(5.79f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 2f)
                verticalLineTo(8.7f)
                lineToRelative(3.41f, 3.42f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.46f, 3.46f)
                lineToRelative(2.28f, 2.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(11.3f, 12.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2f, -2f)
                lineToRelative(2f, 2f)
                close()
                moveTo(5.5f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(8f, -3f)
                curveToRelative(-0.12f, 0f, -0.24f, 0f, -0.35f, 0.02f)
                lineToRelative(2.83f, 2.83f)
                lineToRelative(0.02f, -0.35f)
                verticalLineTo(3.18f)
                arcToRelative(1f, 1f, 0f, false, false, -1.3f, -0.95f)
                lineToRelative(-7f, 2.18f)
                arcToRelative(1f, 1f, 0f, false, false, -0.61f, 0.55f)
                lineToRelative(0.91f, 0.92f)
                verticalLineToRelative(-0.51f)
                lineToRelative(7f, -2.19f)
                verticalLineToRelative(1.95f)
                lineTo(9.1f, 6.98f)
                lineToRelative(0.8f, 0.8f)
                lineToRelative(5.1f, -1.6f)
                verticalLineToRelative(5.32f)
                curveToRelative(-0.42f, -0.31f, -0.94f, -0.5f, -1.5f, -0.5f)
                close()
            }
        }.build()
        return _MusicNoteOff220!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteOff220: ImageVector? = null
