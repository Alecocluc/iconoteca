package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FilmStrip: ImageVector
    get() {
        if (_FilmStrip != null) {
            return _FilmStrip!!
        }
        _FilmStrip = ImageVector.Builder(
            name = "FilmStrip",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(184f, 56f)
                horizontalLineToRelative(32f)
                verticalLineTo(72f)
                horizontalLineTo(184f)
                close()
                moveTo(72f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(184f)
                horizontalLineTo(72f)
                close()
                moveTo(72f, 72f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(72f)
                close()
                moveToRelative(48f, 128f)
                horizontalLineTo(88f)
                verticalLineTo(184f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(0f, -128f)
                horizontalLineTo(88f)
                verticalLineTo(56f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(48f, 128f)
                horizontalLineTo(136f)
                verticalLineTo(184f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(0f, -128f)
                horizontalLineTo(136f)
                verticalLineTo(56f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(48f, 128f)
                horizontalLineTo(184f)
                verticalLineTo(184f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _FilmStrip!!
    }

@Suppress("ObjectPropertyName")
private var _FilmStrip: ImageVector? = null
