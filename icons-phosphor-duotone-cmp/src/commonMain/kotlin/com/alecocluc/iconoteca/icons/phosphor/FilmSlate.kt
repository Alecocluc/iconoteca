package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FilmSlate: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(67.71f, 64.59f)
                lineToRelative(47.79f, 27.6f)
                lineTo(40.43f, 112f)
                lineTo(32.27f, 82f)
                arcToRelative(7.76f, 7.76f, 0f, false, true, 5.58f, -9.52f)
                close()
                moveTo(199.84f, 37.76f)
                arcToRelative(7.9f, 7.9f, 0f, false, false, -9.66f, -5.49f)
                lineTo(126.61f, 49.05f)
                lineTo(174.4f, 76.64f)
                lineTo(208f, 67.77f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 104f)
                horizontalLineTo(102.09f)
                lineTo(210f, 75.51f)
                arcToRelative(8f, 8f, 0f, false, false, 5.68f, -9.84f)
                lineToRelative(-8.16f, -30f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -19.42f, -11.13f)
                lineTo(35.81f, 64.74f)
                arcToRelative(15.75f, 15.75f, 0f, false, false, -9.7f, 7.4f)
                arcToRelative(15.51f, 15.51f, 0f, false, false, -1.55f, 12f)
                lineTo(32f, 111.56f)
                curveToRelative(0f, 0.14f, 0f, 0.29f, 0f, 0.44f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(112f)
                arcTo(8f, 8f, 0f, false, false, 216f, 104f)
                close()
                moveTo(192.16f, 40f)
                lineToRelative(6f, 22.07f)
                lineToRelative(-22.62f, 6f)
                lineTo(147.42f, 51.83f)
                close()
                moveToRelative(-66.69f, 17.6f)
                lineToRelative(28.12f, 16.24f)
                lineToRelative(-36.94f, 9.75f)
                lineTo(88.53f, 67.37f)
                close()
                moveToRelative(-79.4f, 44.62f)
                lineToRelative(-6f, -22.08f)
                lineToRelative(26.5f, -7f)
                lineTo(94.69f, 89.4f)
                close()
                moveTo(208f, 200f)
                horizontalLineTo(48f)
                verticalLineTo(120f)
                horizontalLineTo(208f)
                verticalLineToRelative(80f)
                close()
            }
        }.build()
        return _FilmSlate!!
    }

@Suppress("ObjectPropertyName")
private var _FilmSlate: ImageVector? = null
