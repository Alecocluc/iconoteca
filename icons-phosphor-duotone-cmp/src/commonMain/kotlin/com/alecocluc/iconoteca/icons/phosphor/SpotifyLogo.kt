package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SpotifyLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(31.07f, -46.26f)
                arcToRelative(8f, 8f, 0f, false, true, -10.81f, 3.33f)
                arcToRelative(42.79f, 42.79f, 0f, false, false, -40.52f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -7.48f, -14.14f)
                arcToRelative(59.33f, 59.33f, 0f, false, true, 55.48f, 0f)
                arcTo(8f, 8f, 0f, false, true, 159.07f, 169.74f)
                close()
                moveToRelative(32f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, -10.83f, 3.29f)
                arcToRelative(110.62f, 110.62f, 0f, false, false, -104.46f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -7.54f, -14.12f)
                arcToRelative(126.67f, 126.67f, 0f, false, true, 119.54f, 0f)
                arcTo(8f, 8f, 0f, false, true, 191.06f, 113.76f)
                close()
                moveToRelative(-16f, 28f)
                arcToRelative(8f, 8f, 0f, false, true, -10.82f, 3.3f)
                arcToRelative(77.07f, 77.07f, 0f, false, false, -72.48f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -7.52f, -14.12f)
                arcToRelative(93f, 93f, 0f, false, true, 87.52f, 0f)
                arcTo(8f, 8f, 0f, false, true, 175.06f, 141.76f)
                close()
            }
        }.build()
        return _SpotifyLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SpotifyLogo: ImageVector? = null
