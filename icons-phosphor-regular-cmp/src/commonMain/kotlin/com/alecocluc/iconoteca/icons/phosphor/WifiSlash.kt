package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.WifiSlash: ImageVector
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
                moveTo(213.92f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineToRelative(-52f, -57.15f)
                arcToRelative(60f, 60f, 0f, false, false, -57.41f, 7.24f)
                arcToRelative(8f, 8f, 0f, true, true, -9.42f, -12.93f)
                arcTo(75.43f, 75.43f, 0f, false, true, 128f, 144f)
                curveToRelative(1.28f, 0f, 2.55f, 0f, 3.82f, 0.1f)
                lineTo(104.9f, 114.49f)
                arcTo(108f, 108f, 0f, false, false, 61f, 135.31f)
                arcTo(8f, 8f, 0f, false, true, 49.73f, 134f)
                arcTo(8f, 8f, 0f, false, true, 51f, 122.77f)
                arcToRelative(124.27f, 124.27f, 0f, false, true, 41.71f, -21.66f)
                lineTo(69.37f, 75.4f)
                arcToRelative(155.43f, 155.43f, 0f, false, false, -40.29f, 24f)
                arcTo(8f, 8f, 0f, false, true, 18.92f, 87f)
                arcTo(171.87f, 171.87f, 0f, false, true, 58f, 62.86f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                close()
                moveTo(128f, 192f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 192f)
                close()
                moveTo(237.08f, 87f)
                arcTo(172.3f, 172.3f, 0f, false, false, 106f, 49.4f)
                arcToRelative(8f, 8f, 0f, true, false, 2f, 15.87f)
                arcTo(158.33f, 158.33f, 0f, false, true, 128f, 64f)
                arcToRelative(156.25f, 156.25f, 0f, false, true, 98.92f, 35.37f)
                arcTo(8f, 8f, 0f, false, false, 237.08f, 87f)
                close()
                moveTo(195f, 135.31f)
                arcToRelative(8f, 8f, 0f, false, false, 11.24f, -1.3f)
                arcToRelative(8f, 8f, 0f, false, false, -1.3f, -11.24f)
                arcToRelative(124.25f, 124.25f, 0f, false, false, -51.73f, -24.2f)
                arcTo(8f, 8f, 0f, true, false, 150f, 114.24f)
                arcTo(108.12f, 108.12f, 0f, false, true, 195f, 135.31f)
                close()
            }
        }.build()
        return _WifiSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WifiSlash: ImageVector? = null
