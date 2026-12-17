package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WifiSlash: ImageVector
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
                moveTo(216.88f, 207.93f)
                arcToRelative(12f, 12f, 0f, true, true, -17.76f, 16.14f)
                lineTo(147.78f, 167.6f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, -52.71f, 7.1f)
                arcToRelative(12f, 12f, 0f, false, true, -14.14f, -19.4f)
                arcToRelative(79.35f, 79.35f, 0f, false, true, 41.92f, -15.12f)
                lineTo(103.51f, 118.9f)
                arcToRelative(104.18f, 104.18f, 0f, false, false, -40.06f, 19.55f)
                arcToRelative(12f, 12f, 0f, false, true, -14.9f, -18.81f)
                arcTo(128.46f, 128.46f, 0f, false, true, 85.61f, 99.21f)
                lineToRelative(-17.31f, -19f)
                arcToRelative(151.14f, 151.14f, 0f, false, false, -36.68f, 22.28f)
                arcTo(12f, 12f, 0f, true, true, 16.39f, 83.91f)
                arcToRelative(175.52f, 175.52f, 0f, false, true, 35f, -22.38f)
                lineTo(39.12f, 48.07f)
                arcTo(12f, 12f, 0f, true, true, 56.88f, 31.93f)
                close()
                moveTo(128f, 188f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 188f)
                close()
                moveToRelative(64.55f, -49.55f)
                arcToRelative(12f, 12f, 0f, false, false, 14.9f, -18.81f)
                arcTo(127.27f, 127.27f, 0f, false, false, 170f, 99.05f)
                arcToRelative(12f, 12f, 0f, false, false, -7.87f, 22.67f)
                arcTo(103.62f, 103.62f, 0f, false, true, 192.55f, 138.45f)
                close()
                moveToRelative(47.06f, -54.54f)
                arcTo(176.33f, 176.33f, 0f, false, false, 128f, 44f)
                curveToRelative(-3.94f, 0f, -7.93f, 0.13f, -11.86f, 0.39f)
                arcToRelative(12f, 12f, 0f, true, false, 1.59f, 24f)
                curveToRelative(3.4f, -0.23f, 6.86f, -0.34f, 10.27f, -0.34f)
                arcToRelative(152.24f, 152.24f, 0f, false, true, 96.38f, 34.46f)
                arcToRelative(12f, 12f, 0f, true, false, 15.23f, -18.55f)
                close()
            }
        }.build()
        return _WifiSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WifiSlash: ImageVector? = null
