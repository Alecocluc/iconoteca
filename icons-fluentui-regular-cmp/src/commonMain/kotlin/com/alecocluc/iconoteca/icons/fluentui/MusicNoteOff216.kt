package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MusicNoteOff216: ImageVector
    get() {
        if (_MusicNoteOff216 != null) {
            return _MusicNoteOff216!!
        }
        _MusicNoteOff216 = ImageVector.Builder(
            name = "MusicNoteOff216",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.55f, 13.26f)
                lineToRelative(1.6f, 1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5f, 5.71f)
                verticalLineToRelative(5.56f)
                arcTo(2f, 2f, 0f, true, false, 6f, 13f)
                verticalLineTo(7.35f)
                lineToRelative(0.48f, -0.17f)
                lineToRelative(3.26f, 3.27f)
                arcToRelative(2f, 2f, 0f, true, false, 2.81f, 2.81f)
                close()
                moveToRelative(-0.71f, -0.71f)
                arcToRelative(1f, 1f, 0f, true, true, -1.39f, -1.39f)
                lineToRelative(1.39f, 1.39f)
                close()
                moveTo(4f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(8f, -7.85f)
                lineToRelative(-4.22f, 1.5f)
                lineToRelative(0.78f, 0.79f)
                lineTo(12f, 5.2f)
                verticalLineToRelative(4.67f)
                lineToRelative(1f, 1f)
                verticalLineTo(1.93f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -1.07f, -0.76f)
                lineTo(5.57f, 3.45f)
                lineToRelative(0.78f, 0.78f)
                lineTo(12f, 2.2f)
                verticalLineToRelative(1.94f)
                close()
            }
        }.build()
        return _MusicNoteOff216!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteOff216: ImageVector? = null
