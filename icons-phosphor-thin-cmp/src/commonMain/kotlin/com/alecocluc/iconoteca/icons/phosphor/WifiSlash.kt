package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WifiSlash: ImageVector
    get() {
        if (_WifiSlash != null) {
            return _WifiSlash!!
        }
        _WifiSlash = ImageVector.Builder(
            name = "WifiSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 204f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 204f)
                close()
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(64.72f, 64.34f)
                arcTo(167.64f, 167.64f, 0f, false, false, 21.46f, 90.09f)
                arcToRelative(4f, 4f, 0f, true, false, 5.08f, 6.19f)
                arcTo(159.4f, 159.4f, 0f, false, true, 70.47f, 70.66f)
                lineToRelative(29.64f, 32.61f)
                arcToRelative(120.12f, 120.12f, 0f, false, false, -46.6f, 22.64f)
                arcToRelative(4f, 4f, 0f, false, false, 5f, 6.27f)
                arcToRelative(112f, 112f, 0f, false, true, 47.85f, -22.07f)
                lineTo(142f, 149.37f)
                arcTo(72.6f, 72.6f, 0f, false, false, 128f, 148f)
                arcToRelative(71.49f, 71.49f, 0f, false, false, -42.36f, 13.77f)
                arcTo(4f, 4f, 0f, false, false, 88f, 169f)
                arcToRelative(4.07f, 4.07f, 0f, false, false, 2.36f, -0.76f)
                arcToRelative(64f, 64f, 0f, false, true, 62.11f, -7.38f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(234.54f, 90.09f)
                arcTo(168.33f, 168.33f, 0f, false, false, 128f, 52f)
                arcToRelative(171.08f, 171.08f, 0f, false, false, -21.5f, 1.36f)
                arcToRelative(4f, 4f, 0f, false, false, 1f, 7.94f)
                arcTo(162.68f, 162.68f, 0f, false, true, 128f, 60f)
                arcTo(160.22f, 160.22f, 0f, false, true, 229.46f, 96.28f)
                arcToRelative(4f, 4f, 0f, false, false, 5.08f, -6.19f)
                close()
                moveToRelative(-37f, 42.09f)
                arcToRelative(4f, 4f, 0f, true, false, 5f, -6.27f)
                arcToRelative(120.17f, 120.17f, 0f, false, false, -50.06f, -23.42f)
                arcToRelative(4f, 4f, 0f, true, false, -1.62f, 7.83f)
                arcTo(112.18f, 112.18f, 0f, false, true, 197.52f, 132.18f)
                close()
            }
        }.build()
        return _WifiSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WifiSlash: ImageVector? = null
