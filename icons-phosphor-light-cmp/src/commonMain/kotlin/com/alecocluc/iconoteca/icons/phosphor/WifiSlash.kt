package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WifiSlash: ImageVector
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
                moveTo(138f, 204f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 204f)
                close()
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(61.33f, 63.58f)
                arcToRelative(169.41f, 169.41f, 0f, false, false, -41.14f, 25f)
                arcToRelative(6f, 6f, 0f, true, false, 7.62f, 9.27f)
                arcTo(157.58f, 157.58f, 0f, false, true, 69.91f, 73f)
                lineToRelative(26.48f, 29.13f)
                arcToRelative(122.21f, 122.21f, 0f, false, false, -44.12f, 22.19f)
                arcToRelative(6f, 6f, 0f, false, false, 7.46f, 9.41f)
                arcToRelative(110f, 110f, 0f, false, true, 45.87f, -21.47f)
                lineToRelative(31.13f, 34.25f)
                arcTo(74.4f, 74.4f, 0f, false, false, 128f, 146f)
                arcToRelative(73.44f, 73.44f, 0f, false, false, -43.53f, 14.15f)
                arcTo(6f, 6f, 0f, false, false, 88f, 171f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, 3.53f, -1.15f)
                arcToRelative(62f, 62f, 0f, false, true, 59.76f, -7.31f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(235.81f, 88.55f)
                arcTo(170.32f, 170.32f, 0f, false, false, 128f, 50f)
                arcToRelative(173.45f, 173.45f, 0f, false, false, -21.76f, 1.38f)
                arcToRelative(6f, 6f, 0f, true, false, 1.52f, 11.9f)
                arcTo(160.58f, 160.58f, 0f, false, true, 128f, 62f)
                arcTo(158.26f, 158.26f, 0f, false, true, 228.19f, 97.82f)
                arcToRelative(6f, 6f, 0f, true, false, 7.62f, -9.27f)
                close()
                moveToRelative(-39.54f, 45.2f)
                arcTo(6f, 6f, 0f, false, false, 200f, 135f)
                arcToRelative(6f, 6f, 0f, false, false, 3.73f, -10.7f)
                arcToRelative(122.26f, 122.26f, 0f, false, false, -50.9f, -23.81f)
                arcToRelative(6f, 6f, 0f, true, false, -2.43f, 11.75f)
                arcTo(110f, 110f, 0f, false, true, 196.27f, 133.75f)
                close()
            }
        }.build()
        return _WifiSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WifiSlash: ImageVector? = null
