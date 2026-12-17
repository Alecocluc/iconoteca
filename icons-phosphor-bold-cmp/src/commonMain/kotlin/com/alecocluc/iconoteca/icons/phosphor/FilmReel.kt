package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FilmReel: ImageVector
    get() {
        if (_FilmReel != null) {
            return _FilmReel!!
        }
        _FilmReel = ImageVector.Builder(
            name = "FilmReel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 212f)
                horizontalLineTo(195.8f)
                arcTo(107.94f, 107.94f, 0f, true, false, 128f, 236f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(44f, 128f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, 84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 44f, 128f)
                close()
                moveToRelative(64f, -44f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 84f)
                close()
                moveToRelative(20f, 108f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 192f)
                close()
                moveToRelative(24f, -64f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 152f, 128f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 104f, 128f)
                close()
            }
        }.build()
        return _FilmReel!!
    }

@Suppress("ObjectPropertyName")
private var _FilmReel: ImageVector? = null
