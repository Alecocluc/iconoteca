package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FilmReel: ImageVector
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
                moveTo(224f, 220f)
                horizontalLineTo(167.18f)
                arcTo(100f, 100f, 0f, true, false, 128f, 228f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(36f, 128f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 36f, 128f)
                close()
                moveToRelative(92f, -28f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, -20f)
                arcTo(20f, 20f, 0f, false, false, 128f, 100f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 68f)
                close()
                moveToRelative(20f, 108f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 148f, 176f)
                close()
                moveToRelative(-32f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 176f)
                close()
                moveToRelative(60f, -28f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, -20f)
                arcTo(20f, 20f, 0f, false, false, 176f, 148f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 116f)
                close()
                moveToRelative(-96f, -8f)
                arcToRelative(20f, 20f, 0f, true, false, 20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 80f, 108f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 80f, 140f)
                close()
            }
        }.build()
        return _FilmReel!!
    }

@Suppress("ObjectPropertyName")
private var _FilmReel: ImageVector? = null
