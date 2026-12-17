package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.NoteAdd: ImageVector
    get() {
        if (_NoteAdd != null) {
            return _NoteAdd!!
        }
        _NoteAdd = ImageVector.Builder(
            name = "NoteAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 726f)
                lineTo(510f, 726f)
                lineTo(510f, 597f)
                lineTo(640f, 597f)
                lineTo(640f, 537f)
                lineTo(510f, 537f)
                lineTo(510f, 407f)
                lineTo(450f, 407f)
                lineTo(450f, 537f)
                lineTo(320f, 537f)
                lineTo(320f, 597f)
                lineTo(450f, 597f)
                lineTo(450f, 726f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(551f, 326f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(551f, 326f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _NoteAdd!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd: ImageVector? = null
