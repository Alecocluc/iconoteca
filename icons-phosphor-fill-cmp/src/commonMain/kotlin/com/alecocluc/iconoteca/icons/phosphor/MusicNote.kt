package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MusicNote: ImageVector
    get() {
        if (_MusicNote != null) {
            return _MusicNote!!
        }
        _MusicNote = ImageVector.Builder(
            name = "MusicNote",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.3f, 56.34f)
                lineToRelative(-80f, -24f)
                arcTo(8f, 8f, 0f, false, false, 120f, 40f)
                verticalLineTo(148.26f)
                arcTo(48f, 48f, 0f, true, false, 136f, 184f)
                verticalLineTo(98.75f)
                lineToRelative(69.7f, 20.91f)
                arcTo(8f, 8f, 0f, false, false, 216f, 112f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 210.3f, 56.34f)
                close()
            }
        }.build()
        return _MusicNote!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote: ImageVector? = null
