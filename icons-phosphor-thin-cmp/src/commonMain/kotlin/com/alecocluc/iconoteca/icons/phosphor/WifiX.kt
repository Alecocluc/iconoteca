package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WifiX: ImageVector
    get() {
        if (_WifiX != null) {
            return _WifiX!!
        }
        _WifiX = ImageVector.Builder(
            name = "WifiX",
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
                moveTo(205.66f, 80f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(200f, 74.34f)
                lineTo(178.83f, 53.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(194.34f, 80f)
                lineToRelative(-21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(200f, 85.66f)
                lineToRelative(21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                close()
                moveToRelative(-35.31f, 81.77f)
                arcToRelative(72f, 72f, 0f, false, false, -84.71f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4.71f, 6.46f)
                arcToRelative(64.05f, 64.05f, 0f, false, true, 75.29f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 4.71f, -6.46f)
                close()
                moveToRelative(-26.74f, -101f)
                arcToRelative(4f, 4f, 0f, true, false, 0.78f, -8f)
                curveTo(139f, 52.27f, 133.46f, 52f, 128f, 52f)
                arcTo(168.33f, 168.33f, 0f, false, false, 21.46f, 90.09f)
                arcToRelative(4f, 4f, 0f, true, false, 5.08f, 6.19f)
                arcTo(160.22f, 160.22f, 0f, false, true, 128f, 60f)
                curveTo(133.21f, 60f, 138.46f, 60.25f, 143.61f, 60.75f)
                close()
                moveToRelative(-0.16f, 48.31f)
                arcToRelative(4f, 4f, 0f, false, false, 1.1f, -7.93f)
                arcTo(121.84f, 121.84f, 0f, false, false, 128f, 100f)
                arcToRelative(118.72f, 118.72f, 0f, false, false, -74.48f, 25.91f)
                arcToRelative(4f, 4f, 0f, false, false, 5f, 6.27f)
                arcTo(110.84f, 110.84f, 0f, false, true, 128f, 108f)
                arcTo(113.6f, 113.6f, 0f, false, true, 143.45f, 109.06f)
                close()
            }
        }.build()
        return _WifiX!!
    }

@Suppress("ObjectPropertyName")
private var _WifiX: ImageVector? = null
