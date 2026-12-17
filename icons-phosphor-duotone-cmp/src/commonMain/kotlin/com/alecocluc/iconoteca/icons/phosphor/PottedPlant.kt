package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PottedPlant: ImageVector
    get() {
        if (_PottedPlant != null) {
            return _PottedPlant!!
        }
        _PottedPlant = ImageVector.Builder(
            name = "PottedPlant",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 152f)
                lineToRelative(-14.61f, 65.74f)
                arcToRelative(8f, 8f, 0f, false, true, -7.81f, 6.26f)
                horizontalLineTo(94.42f)
                arcToRelative(8f, 8f, 0f, false, true, -7.81f, -6.26f)
                lineTo(72f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 144f)
                horizontalLineToRelative(-76.7f)
                lineToRelative(2.35f, -2.35f)
                horizontalLineToRelative(0f)
                lineToRelative(20.06f, -20.06f)
                arcToRelative(59.55f, 59.55f, 0f, false, false, 26.1f, 6.36f)
                arcToRelative(49.56f, 49.56f, 0f, false, false, 25.89f, -7.22f)
                curveToRelative(23.72f, -14.36f, 36.43f, -47.6f, 34f, -88.92f)
                arcToRelative(8f, 8f, 0f, false, false, -7.52f, -7.52f)
                curveToRelative(-41.32f, -2.42f, -74.56f, 10.28f, -88.93f, 34f)
                curveToRelative(-9.35f, 15.45f, -9.59f, 34.11f, -0.86f, 52f)
                lineTo(120f, 124.68f)
                lineToRelative(-12.21f, -12.21f)
                curveToRelative(6f, -13.25f, 5.57f, -27f, -1.39f, -38.48f)
                curveTo(95.53f, 56f, 70.6f, 46.4f, 39.73f, 48.22f)
                arcToRelative(8f, 8f, 0f, false, false, -7.51f, 7.51f)
                curveTo(30.4f, 86.6f, 40f, 111.52f, 58f, 122.4f)
                arcTo(38.22f, 38.22f, 0f, false, false, 78f, 128f)
                arcToRelative(45f, 45f, 0f, false, false, 18.52f, -4.19f)
                lineTo(108.69f, 136f)
                lineToRelative(-8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(9.59f)
                lineTo(78.8f, 219.47f)
                arcTo(15.89f, 15.89f, 0f, false, false, 94.42f, 232f)
                horizontalLineToRelative(67.17f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, 15.62f, -12.53f)
                lineTo(190.42f, 160f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(149f, 66.58f)
                curveToRelative(10.46f, -17.26f, 35.23f, -27f, 67f, -26.57f)
                curveToRelative(0.41f, 31.81f, -9.31f, 56.58f, -26.57f, 67f)
                curveToRelative(-11.51f, 7f, -25.4f, 6.54f, -39.28f, -1.18f)
                curveTo(142.42f, 92f, 142f, 78.09f, 149f, 66.58f)
                close()
                moveTo(92.11f, 108.11f)
                curveToRelative(-9.2f, 4.92f, -18.31f, 5.15f, -25.83f, 0.6f)
                curveTo(54.78f, 101.74f, 48.15f, 85.31f, 48f, 64f)
                curveToRelative(21.31f, 0.15f, 37.75f, 6.78f, 44.71f, 18.28f)
                curveTo(97.27f, 89.8f, 97f, 98.91f, 92.11f, 108.11f)
                close()
                moveTo(161.59f, 216f)
                horizontalLineTo(94.42f)
                lineTo(82f, 160f)
                horizontalLineTo(174f)
                close()
            }
        }.build()
        return _PottedPlant!!
    }

@Suppress("ObjectPropertyName")
private var _PottedPlant: ImageVector? = null
