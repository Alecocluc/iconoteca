package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WifiX: ImageVector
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
                moveTo(229.51f, 98.13f)
                arcToRelative(8.21f, 8.21f, 0f, false, true, 0.61f, 11.1f)
                arcToRelative(8f, 8f, 0f, false, true, -11.72f, 0.43f)
                lineTo(200.05f, 91.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.72f, -0.43f)
                arcToRelative(8.21f, 8.21f, 0f, false, true, 0.61f, -11.1f)
                lineTo(188.74f, 80f)
                lineTo(170.63f, 61.89f)
                arcToRelative(8.21f, 8.21f, 0f, false, true, -0.41f, -11.37f)
                arcToRelative(8f, 8f, 0f, false, true, 11.49f, -0.18f)
                lineToRelative(18.34f, 18.35f)
                lineTo(218.4f, 50.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.49f, 0.18f)
                arcToRelative(8.21f, 8.21f, 0f, false, true, -0.41f, 11.37f)
                lineTo(211.37f, 80f)
                close()
                moveTo(212f, 124.71f)
                arcToRelative(23.89f, 23.89f, 0f, false, true, -4.86f, -3.74f)
                lineToRelative(-4.21f, -4.2f)
                arcToRelative(4f, 4f, 0f, false, false, -5.65f, 0f)
                lineTo(193f, 121f)
                arcToRelative(24f, 24f, 0f, false, true, -34.21f, -0.26f)
                curveToRelative(-9.19f, -9.48f, -8.69f, -24.73f, 0.65f, -34.06f)
                lineToRelative(3.81f, -3.82f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                lineTo(159.06f, 73f)
                arcToRelative(24f, 24f, 0f, false, true, 0.06f, -34f)
                horizontalLineToRelative(0f)
                arcToRelative(2.78f, 2.78f, 0f, false, false, -1.52f, -4.71f)
                arcTo(191.86f, 191.86f, 0f, false, false, 128f, 32f)
                arcTo(186.77f, 186.77f, 0f, false, false, 14.28f, 70.1f)
                arcTo(15.93f, 15.93f, 0f, false, false, 8.11f, 80.91f)
                arcTo(15.65f, 15.65f, 0f, false, false, 11.65f, 92.8f)
                lineTo(115.72f, 218.23f)
                arcTo(15.93f, 15.93f, 0f, false, false, 128f, 224f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, false, 12.31f, -5.77f)
                lineToRelative(72.6f, -87.5f)
                arcTo(4f, 4f, 0f, false, false, 212f, 124.71f)
                close()
            }
        }.build()
        return _WifiX!!
    }

@Suppress("ObjectPropertyName")
private var _WifiX: ImageVector? = null
