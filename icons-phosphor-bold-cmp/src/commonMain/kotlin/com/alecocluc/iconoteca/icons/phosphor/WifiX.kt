package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WifiX: ImageVector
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
                moveTo(144f, 204f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 204f)
                close()
                moveTo(217f, 80f)
                lineToRelative(15.52f, -15.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(200f, 63f)
                lineTo(184.49f, 47.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(183f, 80f)
                lineTo(167.51f, 95.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(200f, 97f)
                lineToRelative(15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveToRelative(-41.9f, 75.3f)
                arcToRelative(80f, 80f, 0f, false, false, -94.13f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 14.13f, 19.4f)
                arcToRelative(56f, 56f, 0f, false, true, 65.87f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 14.13f, -19.4f)
                close()
                moveTo(131.71f, 68f)
                horizontalLineToRelative(0.3f)
                arcToRelative(12f, 12f, 0f, false, false, 0.28f, -24f)
                curveToRelative(-1.43f, 0f, -2.86f, 0f, -4.29f, 0f)
                arcTo(176.27f, 176.27f, 0f, false, false, 16.39f, 83.91f)
                arcToRelative(12f, 12f, 0f, true, false, 15.23f, 18.55f)
                arcTo(152.24f, 152.24f, 0f, false, true, 128f, 68f)
                curveTo(129.24f, 68f, 130.48f, 68f, 131.71f, 68f)
                close()
                moveToRelative(-0.12f, 48f)
                arcToRelative(12f, 12f, 0f, false, false, 0.82f, -24f)
                curveTo(131f, 92f, 129.47f, 92f, 128f, 92f)
                arcToRelative(126.66f, 126.66f, 0f, false, false, -79.45f, 27.64f)
                arcToRelative(12f, 12f, 0f, false, false, 14.9f, 18.81f)
                arcTo(102.89f, 102.89f, 0f, false, true, 128f, 116f)
                curveTo(129.2f, 116f, 130.41f, 116f, 131.59f, 116.06f)
                close()
            }
        }.build()
        return _WifiX!!
    }

@Suppress("ObjectPropertyName")
private var _WifiX: ImageVector? = null
