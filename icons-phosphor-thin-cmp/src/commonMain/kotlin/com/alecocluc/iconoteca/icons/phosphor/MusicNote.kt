package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MusicNote: ImageVector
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
                moveTo(209.15f, 60.17f)
                lineToRelative(-80f, -24f)
                arcTo(4f, 4f, 0f, false, false, 124f, 40f)
                verticalLineTo(158.75f)
                arcTo(44f, 44f, 0f, true, false, 132f, 184f)
                verticalLineTo(93.38f)
                lineToRelative(74.85f, 22.45f)
                arcTo(4f, 4f, 0f, false, false, 212f, 112f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 209.15f, 60.17f)
                close()
                moveTo(88f, 220f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 88f, 220f)
                close()
                moveTo(204f, 106.62f)
                lineTo(132f, 85f)
                verticalLineTo(45.38f)
                lineTo(204f, 67f)
                close()
            }
        }.build()
        return _MusicNote!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote: ImageVector? = null
