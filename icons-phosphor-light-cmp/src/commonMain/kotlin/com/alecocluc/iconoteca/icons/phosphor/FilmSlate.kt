package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FilmSlate: ImageVector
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
                moveTo(216f, 106f)
                horizontalLineTo(86.68f)
                lineTo(209.53f, 73.57f)
                arcToRelative(6f, 6f, 0f, false, false, 4.26f, -7.38f)
                lineToRelative(-8.16f, -30f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -17f, -9.72f)
                lineTo(36.32f, 66.67f)
                arcToRelative(13.77f, 13.77f, 0f, false, false, -8.48f, 6.47f)
                arcToRelative(13.57f, 13.57f, 0f, false, false, -1.36f, 10.42f)
                lineTo(34f, 111.34f)
                curveToRelative(0f, 0.22f, 0f, 0.44f, 0f, 0.66f)
                verticalLineToRelative(88f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(112f)
                arcTo(6f, 6f, 0f, false, false, 216f, 106f)
                close()
                moveTo(125.75f, 55.48f)
                lineToRelative(33f, 19.07f)
                lineToRelative(-42.43f, 11.2f)
                lineToRelative(-33f, -19.07f)
                close()
                moveToRelative(66f, -17.41f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 2.34f, 1.26f)
                lineToRelative(6.57f, 24.18f)
                lineTo(175.26f, 70.2f)
                lineToRelative(-33f, -19.07f)
                close()
                moveTo(38.23f, 79.14f)
                arcToRelative(1.85f, 1.85f, 0f, false, true, 1.15f, -0.87f)
                lineTo(66.86f, 71f)
                lineToRelative(33f, 19.08f)
                lineTo(44.66f, 104.68f)
                lineToRelative(-6.6f, -24.27f)
                arcTo(1.63f, 1.63f, 0f, false, true, 38.23f, 79.14f)
                close()
                moveTo(210f, 200f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(118f)
                horizontalLineTo(210f)
                close()
            }
        }.build()
        return _FilmSlate!!
    }

@Suppress("ObjectPropertyName")
private var _FilmSlate: ImageVector? = null
