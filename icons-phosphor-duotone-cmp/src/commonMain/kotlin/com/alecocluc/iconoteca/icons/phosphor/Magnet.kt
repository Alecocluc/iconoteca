package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Magnet: ImageVector
    get() {
        if (_Magnet != null) {
            return _Magnet!!
        }
        _Magnet = ImageVector.Builder(
            name = "Magnet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168.36f, 200.36f)
                lineToRelative(-30f, 29.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.26f, -0.05f)
                lineTo(98.46f, 201f)
                arcToRelative(8f, 8f, 0f, false, true, 0.08f, -11.4f)
                lineToRelative(30f, -29f)
                close()
                moveToRelative(-142f, -82.76f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.28f)
                lineTo(55f, 157.54f)
                arcToRelative(8f, 8f, 0f, false, false, 11.38f, -0.06f)
                lineToRelative(29.18f, -29.92f)
                lineTo(55.77f, 87.77f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(207f, 50.25f)
                arcTo(87.46f, 87.46f, 0f, false, false, 144.6f, 24f)
                horizontalLineToRelative(-0.33f)
                arcTo(87.48f, 87.48f, 0f, false, false, 82f, 49.81f)
                lineTo(50.11f, 82.11f)
                horizontalLineToRelative(0f)
                lineTo(20.61f, 112f)
                arcToRelative(16f, 16f, 0f, false, false, 0.06f, 22.56f)
                lineToRelative(28.66f, 28.66f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, 11.32f, 4.69f)
                horizontalLineToRelative(0.09f)
                arcToRelative(16f, 16f, 0f, false, false, 11.36f, -4.82f)
                lineTo(133f, 100.69f)
                arcToRelative(16.08f, 16.08f, 0f, false, true, 22.41f, -0.21f)
                arcToRelative(15.6f, 15.6f, 0f, false, true, 4.73f, 11.19f)
                arcToRelative(16.89f, 16.89f, 0f, false, true, -4.85f, 12f)
                lineTo(93f, 183.88f)
                arcToRelative(16f, 16f, 0f, false, false, -0.17f, 22.79f)
                lineToRelative(28.66f, 28.66f)
                arcToRelative(16.06f, 16.06f, 0f, false, false, 22.52f, 0.12f)
                lineTo(205.81f, 175f)
                curveTo(240.26f, 140.5f, 240.79f, 84.56f, 207f, 50.25f)
                close()
                moveTo(60.65f, 151.89f)
                lineTo(32f, 123.24f)
                lineTo(55.8f, 99.12f)
                lineToRelative(28.52f, 28.52f)
                close()
                moveTo(132.79f, 224f)
                lineToRelative(-28.68f, -28.65f)
                lineToRelative(24.38f, -23.57f)
                lineTo(157f, 200.32f)
                close()
                moveToRelative(61.76f, -60.44f)
                lineToRelative(-26.11f, 25.54f)
                lineTo(140f, 160.68f)
                lineToRelative(26.44f, -25.57f)
                lineToRelative(0.1f, -0.09f)
                arcToRelative(33f, 33f, 0f, false, false, 9.57f, -23.5f)
                arcTo(31.44f, 31.44f, 0f, false, false, 166.47f, 89f)
                arcToRelative(32.2f, 32.2f, 0f, false, false, -44.9f, 0.5f)
                lineTo(95.49f, 116.18f)
                lineTo(67f, 87.74f)
                lineTo(93.35f, 61.09f)
                arcTo(71.51f, 71.51f, 0f, false, true, 144.27f, 40f)
                horizontalLineToRelative(0.27f)
                arcToRelative(71.55f, 71.55f, 0f, false, true, 51.05f, 21.48f)
                curveTo(223.25f, 89.55f, 222.75f, 135.38f, 194.55f, 163.58f)
                close()
            }
        }.build()
        return _Magnet!!
    }

@Suppress("ObjectPropertyName")
private var _Magnet: ImageVector? = null
