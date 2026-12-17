package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MusicNote: ImageVector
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
                moveTo(209.72f, 58.25f)
                lineToRelative(-80f, -24f)
                arcTo(6f, 6f, 0f, false, false, 122f, 40f)
                verticalLineTo(153.05f)
                arcTo(46f, 46f, 0f, true, false, 134f, 184f)
                verticalLineTo(96.06f)
                lineToRelative(72.28f, 21.69f)
                arcTo(6f, 6f, 0f, false, false, 214f, 112f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 209.72f, 58.25f)
                close()
                moveTo(88f, 218f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 88f, 218f)
                close()
                moveTo(202f, 103.94f)
                lineToRelative(-68f, -20.4f)
                verticalLineTo(48.06f)
                lineToRelative(68f, 20.4f)
                close()
            }
        }.build()
        return _MusicNote!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote: ImageVector? = null
