package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MusicNoteSimple: ImageVector
    get() {
        if (_MusicNoteSimple != null) {
            return _MusicNoteSimple!!
        }
        _MusicNoteSimple = ImageVector.Builder(
            name = "MusicNoteSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 184f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 128f, 184f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.3f, 56.34f)
                lineToRelative(-80f, -24f)
                arcTo(8f, 8f, 0f, false, false, 120f, 40f)
                verticalLineTo(148.26f)
                arcTo(48f, 48f, 0f, true, false, 136f, 184f)
                verticalLineTo(50.75f)
                lineToRelative(69.7f, 20.91f)
                arcToRelative(8f, 8f, 0f, true, false, 4.6f, -15.32f)
                close()
                moveTo(88f, 216f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 88f, 216f)
                close()
            }
        }.build()
        return _MusicNoteSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteSimple: ImageVector? = null
