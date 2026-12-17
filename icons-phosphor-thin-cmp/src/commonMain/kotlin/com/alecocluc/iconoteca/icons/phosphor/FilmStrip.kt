package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FilmStrip: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveTo(36f, 84f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(88f)
                horizontalLineTo(36f)
                close()
                moveToRelative(96f, -8f)
                verticalLineTo(52f)
                horizontalLineToRelative(40f)
                verticalLineTo(76f)
                close()
                moveToRelative(-8f, 0f)
                horizontalLineTo(84f)
                verticalLineTo(52f)
                horizontalLineToRelative(40f)
                close()
                moveToRelative(0f, 104f)
                verticalLineToRelative(24f)
                horizontalLineTo(84f)
                verticalLineTo(180f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                horizontalLineTo(132f)
                close()
                moveToRelative(0f, -8f)
                verticalLineTo(84f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(88f)
                close()
                moveTo(220f, 56f)
                verticalLineTo(76f)
                horizontalLineTo(180f)
                verticalLineTo(52f)
                horizontalLineToRelative(36f)
                arcTo(4f, 4f, 0f, false, true, 220f, 56f)
                close()
                moveTo(40f, 52f)
                horizontalLineTo(76f)
                verticalLineTo(76f)
                horizontalLineTo(36f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 40f, 52f)
                close()
                moveTo(36f, 200f)
                verticalLineTo(180f)
                horizontalLineTo(76f)
                verticalLineToRelative(24f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 200f)
                close()
                moveToRelative(180f, 4f)
                horizontalLineTo(180f)
                verticalLineTo(180f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 216f, 204f)
                close()
            }
        }.build()
        return _FilmStrip!!
    }

@Suppress("ObjectPropertyName")
private var _FilmStrip: ImageVector? = null
