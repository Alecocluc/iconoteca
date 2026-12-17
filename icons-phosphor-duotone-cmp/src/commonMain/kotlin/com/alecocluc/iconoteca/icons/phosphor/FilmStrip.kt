package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FilmStrip: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(32f, 176f)
                horizontalLineTo(224f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                close()
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(80f)
                horizontalLineTo(224f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
            }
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
                moveTo(40f, 88f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(80f)
                horizontalLineTo(40f)
                close()
                moveToRelative(96f, -16f)
                verticalLineTo(56f)
                horizontalLineToRelative(32f)
                verticalLineTo(72f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(88f)
                verticalLineTo(56f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(0f, 112f)
                verticalLineToRelative(16f)
                horizontalLineTo(88f)
                verticalLineTo(184f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                horizontalLineTo(136f)
                close()
                moveToRelative(0f, -16f)
                verticalLineTo(88f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(80f, -96f)
                horizontalLineTo(184f)
                verticalLineTo(56f)
                horizontalLineToRelative(32f)
                close()
                moveTo(72f, 56f)
                verticalLineTo(72f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                close()
                moveTo(40f, 184f)
                horizontalLineTo(72f)
                verticalLineToRelative(16f)
                horizontalLineTo(40f)
                close()
                moveToRelative(176f, 16f)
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
