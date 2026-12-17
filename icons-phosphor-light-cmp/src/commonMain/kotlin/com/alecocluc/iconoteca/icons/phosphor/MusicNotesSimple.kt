package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MusicNotesSimple: ImageVector
    get() {
        if (_MusicNotesSimple != null) {
            return _MusicNotesSimple!!
        }
        _MusicNotesSimple = ImageVector.Builder(
            name = "MusicNotesSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211.69f, 27.27f)
                arcToRelative(6f, 6f, 0f, false, false, -5.15f, -1.09f)
                lineToRelative(-128f, 32f)
                arcTo(6f, 6f, 0f, false, false, 74f, 64f)
                verticalLineTo(178.11f)
                arcTo(34f, 34f, 0f, true, false, 86f, 204f)
                verticalLineTo(68.68f)
                lineToRelative(116f, -29f)
                verticalLineTo(146.11f)
                arcTo(34f, 34f, 0f, true, false, 214f, 172f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 211.69f, 27.27f)
                close()
                moveTo(52f, 226f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 52f, 226f)
                close()
                moveToRelative(128f, -32f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 180f, 194f)
                close()
            }
        }.build()
        return _MusicNotesSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotesSimple: ImageVector? = null
