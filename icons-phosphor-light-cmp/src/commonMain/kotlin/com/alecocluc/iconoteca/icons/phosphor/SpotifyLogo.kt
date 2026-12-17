package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpotifyLogo: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(29.31f, -49.2f)
                arcToRelative(6f, 6f, 0f, false, true, -8.11f, 2.51f)
                arcToRelative(44.75f, 44.75f, 0f, false, false, -42.4f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, -5.6f, -10.62f)
                arcToRelative(57.37f, 57.37f, 0f, false, true, 53.6f, 0f)
                arcTo(6f, 6f, 0f, false, true, 157.31f, 168.8f)
                close()
                moveToRelative(32f, -56f)
                arcToRelative(6f, 6f, 0f, false, true, -8.12f, 2.46f)
                arcToRelative(112.67f, 112.67f, 0f, false, false, -106.34f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, -5.66f, -10.58f)
                arcToRelative(124.65f, 124.65f, 0f, false, true, 117.66f, 0f)
                arcTo(6f, 6f, 0f, false, true, 189.29f, 112.82f)
                close()
                moveToRelative(-16f, 28f)
                arcTo(6f, 6f, 0f, false, true, 168f, 144f)
                arcToRelative(6.07f, 6.07f, 0f, false, true, -2.82f, -0.7f)
                arcToRelative(79f, 79f, 0f, false, false, -74.36f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, -5.64f, -10.6f)
                arcToRelative(91f, 91f, 0f, false, true, 85.64f, 0f)
                arcTo(6f, 6f, 0f, false, true, 173.3f, 140.82f)
                close()
            }
        }.build()
        return _SpotifyLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SpotifyLogo: ImageVector? = null
