package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MusicNoteSimple: ImageVector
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
            ) {
                moveTo(209.72f, 58.25f)
                lineToRelative(-80f, -24f)
                arcTo(6f, 6f, 0f, false, false, 122f, 40f)
                verticalLineTo(153.05f)
                arcTo(46f, 46f, 0f, true, false, 134f, 184f)
                verticalLineTo(48.06f)
                lineToRelative(72.27f, 21.69f)
                arcToRelative(6f, 6f, 0f, true, false, 3.45f, -11.5f)
                close()
                moveTo(88f, 218f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 88f, 218f)
                close()
            }
        }.build()
        return _MusicNoteSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteSimple: ImageVector? = null
