package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MusicNotesSimple: ImageVector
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
                moveTo(215.38f, 22.54f)
                arcToRelative(12f, 12f, 0f, false, false, -10.29f, -2.18f)
                lineToRelative(-128f, 32f)
                arcTo(12f, 12f, 0f, false, false, 68f, 64f)
                verticalLineTo(167.35f)
                arcTo(40f, 40f, 0f, true, false, 92f, 204f)
                verticalLineTo(73.37f)
                lineToRelative(104f, -26f)
                verticalLineToRelative(88f)
                arcTo(40f, 40f, 0f, true, false, 220f, 172f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 215.38f, 22.54f)
                close()
                moveTo(52f, 220f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 52f, 220f)
                close()
                moveToRelative(128f, -32f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 180f, 188f)
                close()
            }
        }.build()
        return _MusicNotesSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotesSimple: ImageVector? = null
