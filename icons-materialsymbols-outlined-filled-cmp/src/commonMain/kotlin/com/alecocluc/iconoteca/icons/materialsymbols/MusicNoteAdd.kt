package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MusicNoteAdd: ImageVector
    get() {
        if (_MusicNoteAdd != null) {
            return _MusicNoteAdd!!
        }
        _MusicNoteAdd = ImageVector.Builder(
            name = "MusicNoteAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(369.5f, 796.5f)
                quadTo(326f, 753f, 326f, 690f)
                quadTo(326f, 627f, 369.5f, 583.5f)
                quadTo(413f, 540f, 476f, 540f)
                quadTo(504f, 540f, 526.5f, 548f)
                quadTo(549f, 556f, 566f, 570f)
                lineTo(566f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 255f)
                lineTo(626f, 255f)
                lineTo(626f, 690f)
                quadTo(626f, 753f, 582.5f, 796.5f)
                quadTo(539f, 840f, 476f, 840f)
                quadTo(413f, 840f, 369.5f, 796.5f)
                close()
                moveTo(290f, 440f)
                lineTo(290f, 310f)
                lineTo(160f, 310f)
                lineTo(160f, 250f)
                lineTo(290f, 250f)
                lineTo(290f, 120f)
                lineTo(350f, 120f)
                lineTo(350f, 250f)
                lineTo(480f, 250f)
                lineTo(480f, 310f)
                lineTo(350f, 310f)
                lineTo(350f, 440f)
                lineTo(290f, 440f)
                close()
            }
        }.build()
        return _MusicNoteAdd!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteAdd: ImageVector? = null
