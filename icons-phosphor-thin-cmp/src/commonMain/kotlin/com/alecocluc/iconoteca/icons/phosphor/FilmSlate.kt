package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FilmSlate: ImageVector
    get() {
        if (_FilmSlate != null) {
            return _FilmSlate!!
        }
        _FilmSlate = ImageVector.Builder(
            name = "FilmSlate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 108f)
                horizontalLineTo(71.26f)
                lineTo(209f, 71.64f)
                arcToRelative(4f, 4f, 0f, false, false, 2.84f, -4.92f)
                lineToRelative(-8.16f, -30f)
                arcToRelative(11.92f, 11.92f, 0f, false, false, -14.54f, -8.31f)
                lineTo(36.83f, 68.61f)
                arcToRelative(11.78f, 11.78f, 0f, false, false, -7.26f, 5.53f)
                arcTo(11.59f, 11.59f, 0f, false, false, 28.41f, 83f)
                lineToRelative(7.67f, 28.19f)
                arcTo(3.87f, 3.87f, 0f, false, false, 36f, 112f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(112f)
                arcTo(4f, 4f, 0f, false, false, 216f, 108f)
                close()
                moveTo(126f, 53.33f)
                lineToRelative(38f, 21.92f)
                lineTo(116.08f, 87.9f)
                lineTo(78.12f, 66f)
                close()
                moveToRelative(65.16f, -17.2f)
                arcToRelative(4f, 4f, 0f, false, true, 1f, -0.13f)
                arcTo(3.88f, 3.88f, 0f, false, true, 196f, 38.81f)
                lineToRelative(7.1f, 26.12f)
                lineTo(175f, 72.35f)
                lineTo(137f, 50.43f)
                close()
                moveToRelative(-154.7f, 42f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, 2.37f, -1.8f)
                lineToRelative(28.27f, -7.46f)
                lineToRelative(38f, 21.91f)
                lineTo(43.25f, 107.12f)
                lineTo(36.13f, 80.94f)
                arcTo(3.66f, 3.66f, 0f, false, true, 36.5f, 78.14f)
                close()
                moveTo(212f, 200f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(116f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _FilmSlate!!
    }

@Suppress("ObjectPropertyName")
private var _FilmSlate: ImageVector? = null
