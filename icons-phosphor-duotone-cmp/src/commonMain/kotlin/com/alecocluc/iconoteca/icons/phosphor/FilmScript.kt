package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FilmScript: ImageVector
    get() {
        if (_FilmScript != null) {
            return _FilmScript!!
        }
        _FilmScript = ImageVector.Builder(
            name = "FilmScript",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveToRelative(0f, 192f)
                horizontalLineTo(56f)
                verticalLineTo(40f)
                horizontalLineTo(200f)
                verticalLineTo(216f)
                close()
                moveTo(96f, 80f)
                arcTo(12f, 12f, 0f, true, true, 84f, 68f)
                arcTo(12f, 12f, 0f, false, true, 96f, 80f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 96f, 176f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 96f, 128f)
                close()
            }
        }.build()
        return _FilmScript!!
    }

@Suppress("ObjectPropertyName")
private var _FilmScript: ImageVector? = null
