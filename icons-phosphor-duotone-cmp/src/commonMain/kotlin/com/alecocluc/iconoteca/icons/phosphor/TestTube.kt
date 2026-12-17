package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TestTube: ImageVector
    get() {
        if (_TestTube != null) {
            return _TestTube!!
        }
        _TestTube = ImageVector.Builder(
            name = "TestTube",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(167.18f, 140.82f)
                lineTo(94.77f, 213.23f)
                arcToRelative(36.77f, 36.77f, 0f, false, true, -52f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(36.77f, 36.77f, 0f, false, true, 0f, -52f)
                lineToRelative(30f, -30f)
                curveToRelative(9.37f, -3.65f, 25.78f, -6.36f, 47.18f, 4.82f)
                reflectiveCurveTo(157.81f, 144.47f, 167.18f, 140.82f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 86.34f)
                lineToRelative(-60f, -60f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(37.11f, 155.57f)
                arcToRelative(44.77f, 44.77f, 0f, false, false, 63.32f, 63.32f)
                lineTo(212.32f, 107f)
                lineToRelative(22.21f, -7.4f)
                arcToRelative(8f, 8f, 0f, false, false, 3.13f, -13.25f)
                close()
                moveTo(89.11f, 207.57f)
                arcToRelative(28.77f, 28.77f, 0f, false, true, -40.68f, -40.68f)
                lineToRelative(28.8f, -28.8f)
                curveToRelative(8.47f, -2.9f, 21.75f, -4f, 39.07f, 5f)
                curveToRelative(10.6f, 5.54f, 20.18f, 8f, 28.56f, 8.73f)
                close()
                moveTo(205.47f, 92.41f)
                arcToRelative(8f, 8f, 0f, false, false, -3.13f, 1.93f)
                lineToRelative(-39.57f, 39.57f)
                curveToRelative(-8.47f, 2.9f, -21.75f, 4f, -39.07f, -5f)
                curveToRelative(-10.6f, -5.54f, -20.18f, -8f, -28.56f, -8.73f)
                lineTo(172f, 43.31f)
                lineTo(217.19f, 88.5f)
                close()
            }
        }.build()
        return _TestTube!!
    }

@Suppress("ObjectPropertyName")
private var _TestTube: ImageVector? = null
