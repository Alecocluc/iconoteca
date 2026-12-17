package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FilmReel: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcToRelative(96f, 96f, 0f, true, false, 96f, 96f)
                arcTo(96f, 96f, 0f, false, false, 128f, 32f)
                close()
                moveTo(80f, 144f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 80f, 144f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 192f)
                close()
                moveToRelative(0f, -96f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 96f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 216f)
                horizontalLineTo(183.36f)
                arcTo(103.95f, 103.95f, 0f, true, false, 128f, 232f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(40f, 128f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, 88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 40f, 128f)
                close()
                moveToRelative(88f, -24f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, -24f)
                arcTo(24f, 24f, 0f, false, false, 128f, 104f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 72f)
                close()
                moveToRelative(24f, 104f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 152f, 176f)
                close()
                moveToRelative(-32f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 120f, 176f)
                close()
                moveToRelative(56f, -24f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, -24f)
                arcTo(24f, 24f, 0f, false, false, 176f, 152f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 176f, 120f)
                close()
                moveTo(80f, 104f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 80f, 104f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 80f, 136f)
                close()
            }
        }.build()
        return _FilmReel!!
    }

@Suppress("ObjectPropertyName")
private var _FilmReel: ImageVector? = null
