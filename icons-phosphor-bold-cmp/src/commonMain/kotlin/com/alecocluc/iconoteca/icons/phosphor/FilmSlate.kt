package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FilmSlate: ImageVector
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
                moveTo(216f, 100f)
                horizontalLineTo(132.92f)
                lineToRelative(78.14f, -20.63f)
                arcToRelative(12f, 12f, 0f, false, false, 8.52f, -14.75f)
                lineToRelative(-8.16f, -30f)
                arcToRelative(19.94f, 19.94f, 0f, false, false, -24.3f, -13.95f)
                lineTo(34.79f, 60.87f)
                arcToRelative(19.74f, 19.74f, 0f, false, false, -12.14f, 9.27f)
                arcToRelative(19.48f, 19.48f, 0f, false, false, -1.95f, 15f)
                lineTo(28f, 112f)
                verticalLineToRelative(88f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(112f)
                arcTo(12f, 12f, 0f, false, false, 216f, 100f)
                close()
                moveTo(124.89f, 61.91f)
                lineToRelative(18.29f, 10.56f)
                lineToRelative(-25.95f, 6.85f)
                lineTo(98.94f, 68.76f)
                close()
                moveToRelative(64.45f, -17f)
                lineToRelative(3.91f, 14.35f)
                lineToRelative(-17.13f, 4.52f)
                lineTo(157.83f, 53.21f)
                close()
                moveTo(66f, 77.46f)
                lineTo(84.29f, 88f)
                lineToRelative(-35.4f, 9.35f)
                lineTo(45f, 83f)
                close()
                moveTo(204f, 196f)
                horizontalLineTo(52f)
                verticalLineTo(124f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _FilmSlate!!
    }

@Suppress("ObjectPropertyName")
private var _FilmSlate: ImageVector? = null
