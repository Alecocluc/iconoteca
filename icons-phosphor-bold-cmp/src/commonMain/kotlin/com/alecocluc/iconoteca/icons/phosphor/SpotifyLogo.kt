package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SpotifyLogo: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(66.59f, -84.36f)
                arcToRelative(12f, 12f, 0f, false, true, -16.24f, 4.93f)
                arcToRelative(106.7f, 106.7f, 0f, false, false, -100.7f, 0f)
                arcTo(11.83f, 11.83f, 0f, false, true, 72f, 134f)
                arcToRelative(12f, 12f, 0f, false, true, -5.66f, -22.58f)
                arcToRelative(130.61f, 130.61f, 0f, false, true, 123.3f, 0f)
                arcTo(12f, 12f, 0f, false, true, 194.59f, 127.64f)
                close()
                moveToRelative(-16f, 36f)
                arcToRelative(12f, 12f, 0f, false, true, -16.23f, 5f)
                arcToRelative(73f, 73f, 0f, false, false, -68.72f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -11.28f, -21.18f)
                arcToRelative(97f, 97f, 0f, false, true, 91.28f, 0f)
                arcTo(12f, 12f, 0f, false, true, 178.59f, 163.64f)
                close()
            }
        }.build()
        return _SpotifyLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SpotifyLogo: ImageVector? = null
