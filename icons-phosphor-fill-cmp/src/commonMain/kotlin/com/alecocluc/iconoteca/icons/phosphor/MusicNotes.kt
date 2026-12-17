package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MusicNotes: ImageVector
    get() {
        if (_MusicNotes != null) {
            return _MusicNotes!!
        }
        _MusicNotes = ImageVector.Builder(
            name = "MusicNotes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.92f, 25.71f)
                arcToRelative(7.89f, 7.89f, 0f, false, false, -6.86f, -1.46f)
                lineToRelative(-128f, 32f)
                arcTo(8f, 8f, 0f, false, false, 72f, 64f)
                verticalLineTo(174.1f)
                arcTo(36f, 36f, 0f, true, false, 88f, 204f)
                verticalLineTo(110.25f)
                lineToRelative(112f, -28f)
                verticalLineTo(142.1f)
                arcTo(36f, 36f, 0f, true, false, 216f, 172f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 212.92f, 25.71f)
                close()
            }
        }.build()
        return _MusicNotes!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNotes: ImageVector? = null
