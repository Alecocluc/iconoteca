package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Guitar: ImageVector
    get() {
        if (_Guitar != null) {
            return _Guitar!!
        }
        _Guitar = ImageVector.Builder(
            name = "Guitar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244.24f, 43.76f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.7f, 8.21f)
                lineTo(140.9f, 82.62f)
                curveTo(118.54f, 70.42f, 93.29f, 71f, 78.17f, 86.16f)
                arcToRelative(39.94f, 39.94f, 0f, false, false, -9f, 13.69f)
                arcTo(10.24f, 10.24f, 0f, false, true, 59.87f, 106f)
                curveToRelative(-14.06f, 0.48f, -26.27f, 5.5f, -35.3f, 14.53f)
                curveTo(13f, 132.18f, 8f, 149f, 10.72f, 167.79f)
                curveTo(13.32f, 186f, 22.78f, 204f, 37.37f, 218.63f)
                reflectiveCurveTo(70f, 242.68f, 88.21f, 245.28f)
                arcToRelative(70f, 70f, 0f, false, false, 9.88f, 0.72f)
                curveToRelative(14.79f, 0f, 27.81f, -5f, 37.35f, -14.57f)
                curveToRelative(9f, -9f, 14.05f, -21.23f, 14.53f, -35.3f)
                arcToRelative(10.24f, 10.24f, 0f, false, true, 6.18f, -9.35f)
                arcToRelative(39.94f, 39.94f, 0f, false, false, 13.69f, -8.95f)
                curveToRelative(15.12f, -15.12f, 15.74f, -40.37f, 3.54f, -62.73f)
                lineTo(236f, 52.46f)
                arcToRelative(6f, 6f, 0f, false, false, 8.22f, -8.7f)
                close()
                moveTo(200f, 71.51f)
                lineTo(184.49f, 56f)
                lineTo(212f, 28.48f)
                lineTo(227.52f, 44f)
                close()
                moveToRelative(-38.64f, 97.84f)
                arcToRelative(28.06f, 28.06f, 0f, false, true, -9.63f, 6.27f)
                arcTo(22.22f, 22.22f, 0f, false, false, 138f, 195.72f)
                curveToRelative(-0.37f, 11f, -4.18f, 20.39f, -11f, 27.22f)
                curveToRelative(-8.89f, 8.89f, -22f, 12.61f, -37f, 10.46f)
                curveToRelative(-15.65f, -2.23f, -31.29f, -10.49f, -44.06f, -23.25f)
                reflectiveCurveToRelative(-21f, -28.41f, -23.25f, -44.06f)
                curveToRelative(-2.15f, -15f, 1.57f, -28.16f, 10.46f, -37.05f)
                curveToRelative(6.83f, -6.84f, 16.25f, -10.65f, 27.22f, -11f)
                horizontalLineToRelative(0f)
                arcToRelative(22.21f, 22.21f, 0f, false, false, 20.1f, -13.76f)
                arcToRelative(28.12f, 28.12f, 0f, false, true, 6.27f, -9.62f)
                curveTo(92.52f, 88.77f, 100.57f, 86f, 109.44f, 86f)
                arcTo(52.74f, 52.74f, 0f, false, true, 132f, 91.49f)
                lineTo(109.4f, 114.12f)
                arcToRelative(30f, 30f, 0f, true, false, 32.48f, 32.48f)
                lineTo(164.52f, 124f)
                curveTo(172.63f, 140.82f, 172f, 158.68f, 161.36f, 169.35f)
                close()
                moveTo(151f, 105f)
                arcToRelative(72.26f, 72.26f, 0f, false, true, 7.17f, 8.35f)
                lineTo(139.5f, 132f)
                arcTo(30.18f, 30.18f, 0f, false, false, 124f, 116.5f)
                lineToRelative(18.62f, -18.62f)
                arcTo(73f, 73f, 0f, false, true, 151f, 105f)
                close()
                moveTo(112f, 126f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                horizontalLineToRelative(0f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, -18f)
                close()
                moveToRelative(47.43f, -29.44f)
                arcToRelative(83.26f, 83.26f, 0f, false, false, -8.27f, -7.23f)
                lineTo(176f, 64.48f)
                lineTo(191.52f, 80f)
                lineToRelative(-24.84f, 24.83f)
                arcTo(83.31f, 83.31f, 0f, false, false, 159.44f, 96.55f)
                close()
                moveToRelative(-67.19f, 99.2f)
                arcToRelative(6f, 6f, 0f, true, true, -8.49f, 8.48f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
            }
        }.build()
        return _Guitar!!
    }

@Suppress("ObjectPropertyName")
private var _Guitar: ImageVector? = null
