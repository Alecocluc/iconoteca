package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.WifiX: ImageVector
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
                moveTo(229.66f, 98.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(200f, 91.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(188.69f, 80f)
                lineTo(170.34f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(200f, 68.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(211.31f, 80f)
                close()
                moveTo(128f, 192f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 192f)
                close()
                moveToRelative(44.71f, -33.47f)
                arcToRelative(76.05f, 76.05f, 0f, false, false, -89.42f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 9.42f, 12.94f)
                arcToRelative(60f, 60f, 0f, false, true, 70.58f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 9.42f, -12.94f)
                close()
                moveToRelative(-29.48f, -93.8f)
                arcToRelative(8f, 8f, 0f, true, false, 1.54f, -15.92f)
                curveTo(139.24f, 48.27f, 133.59f, 48f, 128f, 48f)
                arcTo(172.35f, 172.35f, 0f, false, false, 18.92f, 87f)
                arcTo(8f, 8f, 0f, true, false, 29.08f, 99.37f)
                arcTo(156.25f, 156.25f, 0f, false, true, 128f, 64f)
                curveTo(133.08f, 64f, 138.2f, 64.25f, 143.23f, 64.73f)
                close()
                moveTo(142.91f, 113f)
                arcToRelative(8f, 8f, 0f, false, false, 2.18f, -15.85f)
                arcTo(124.75f, 124.75f, 0f, false, false, 128f, 96f)
                arcToRelative(122.74f, 122.74f, 0f, false, false, -77f, 26.77f)
                arcTo(8f, 8f, 0f, false, false, 56f, 137f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, 5f, -1.73f)
                arcTo(106.87f, 106.87f, 0f, false, true, 128f, 112f)
                arcTo(109f, 109f, 0f, false, true, 142.91f, 113f)
                close()
            }
        }.build()
        return _WifiX!!
    }

@Suppress("ObjectPropertyName")
private var _WifiX: ImageVector? = null
