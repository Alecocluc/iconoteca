package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FilmStrip: ImageVector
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
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveTo(44f, 100f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(56f)
                horizontalLineTo(44f)
                close()
                moveToRelative(96f, -24f)
                verticalLineTo(60f)
                horizontalLineToRelative(24f)
                verticalLineTo(76f)
                close()
                moveToRelative(-24f, 0f)
                horizontalLineTo(92f)
                verticalLineTo(60f)
                horizontalLineToRelative(24f)
                close()
                moveToRelative(0f, 104f)
                verticalLineToRelative(16f)
                horizontalLineTo(92f)
                verticalLineTo(180f)
                close()
                moveToRelative(24f, 0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(16f)
                horizontalLineTo(140f)
                close()
                moveToRelative(0f, -24f)
                verticalLineTo(100f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(56f)
                close()
                moveToRelative(72f, -80f)
                horizontalLineTo(188f)
                verticalLineTo(60f)
                horizontalLineToRelative(24f)
                close()
                moveTo(68f, 60f)
                verticalLineTo(76f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                close()
                moveTo(44f, 180f)
                horizontalLineTo(68f)
                verticalLineToRelative(16f)
                horizontalLineTo(44f)
                close()
                moveToRelative(144f, 16f)
                verticalLineTo(180f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _FilmStrip!!
    }

@Suppress("ObjectPropertyName")
private var _FilmStrip: ImageVector? = null
