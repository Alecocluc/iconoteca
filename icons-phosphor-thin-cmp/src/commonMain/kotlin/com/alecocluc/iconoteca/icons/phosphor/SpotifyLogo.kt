package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SpotifyLogo: ImageVector
    get() {
        if (_SpotifyLogo != null) {
            return _SpotifyLogo!!
        }
        _SpotifyLogo = ImageVector.Builder(
            name = "SpotifyLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(27.54f, -52.13f)
                arcToRelative(4f, 4f, 0f, false, true, -5.41f, 1.67f)
                arcToRelative(46.73f, 46.73f, 0f, false, false, -44.26f, 0f)
                arcTo(4.07f, 4.07f, 0f, false, true, 104f, 170f)
                arcToRelative(4f, 4f, 0f, false, true, -1.87f, -7.54f)
                arcToRelative(55.39f, 55.39f, 0f, false, true, 51.74f, 0f)
                arcTo(4f, 4f, 0f, false, true, 155.54f, 167.87f)
                close()
                moveToRelative(32f, -56f)
                arcToRelative(4f, 4f, 0f, false, true, -5.41f, 1.65f)
                arcToRelative(114.67f, 114.67f, 0f, false, false, -108.24f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -3.76f, -7.06f)
                arcToRelative(122.65f, 122.65f, 0f, false, true, 115.76f, 0f)
                arcTo(4f, 4f, 0f, false, true, 187.53f, 111.87f)
                close()
                moveToRelative(-16f, 28f)
                arcToRelative(4f, 4f, 0f, false, true, -5.41f, 1.65f)
                arcToRelative(81f, 81f, 0f, false, false, -76.24f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -3.76f, -7.06f)
                arcToRelative(89f, 89f, 0f, false, true, 83.76f, 0f)
                arcTo(4f, 4f, 0f, false, true, 171.53f, 139.88f)
                close()
            }
        }.build()
        return _SpotifyLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SpotifyLogo: ImageVector? = null
