package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MusicNoteSimple: ImageVector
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
                moveTo(211.45f, 52.51f)
                lineToRelative(-80f, -24f)
                arcTo(12f, 12f, 0f, false, false, 116f, 40f)
                verticalLineTo(140.22f)
                arcTo(52f, 52f, 0f, true, false, 140f, 184f)
                verticalLineTo(56.13f)
                lineToRelative(64.55f, 19.36f)
                arcToRelative(12f, 12f, 0f, true, false, 6.9f, -23f)
                close()
                moveTo(88f, 212f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 88f, 212f)
                close()
            }
        }.build()
        return _MusicNoteSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteSimple: ImageVector? = null
