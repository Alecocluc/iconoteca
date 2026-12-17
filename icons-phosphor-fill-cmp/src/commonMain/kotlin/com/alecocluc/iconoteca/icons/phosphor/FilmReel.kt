package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FilmReel: ImageVector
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
                moveTo(224f, 216f)
                horizontalLineTo(183.36f)
                arcTo(103.95f, 103.95f, 0f, true, false, 128f, 232f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(80f, 148f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 80f, 148f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 196f)
                close()
                moveToRelative(0f, -96f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 100f)
                close()
                moveToRelative(28f, 28f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 156f, 128f)
                close()
            }
        }.build()
        return _FilmReel!!
    }

@Suppress("ObjectPropertyName")
private var _FilmReel: ImageVector? = null
