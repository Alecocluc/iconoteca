package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Football: ImageVector
    get() {
        if (_Football != null) {
            return _Football!!
        }
        _Football = ImageVector.Builder(
            name = "Football",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233.06f, 53.18f)
                arcToRelative(37f, 37f, 0f, false, false, -30.24f, -30.24f)
                curveToRelative(-15.24f, -2.58f, -38.75f, -4.78f, -64.26f, -0.61f)
                curveTo(107.66f, 27.39f, 81.56f, 40.39f, 61f, 61f)
                reflectiveCurveToRelative(-33.59f, 46.68f, -38.65f, 77.58f)
                curveToRelative(-4.17f, 25.51f, -2f, 49f, 0.61f, 64.26f)
                arcToRelative(37f, 37f, 0f, false, false, 30.24f, 30.24f)
                arcTo(209.43f, 209.43f, 0f, false, false, 87.9f, 236f)
                arcToRelative(184.13f, 184.13f, 0f, false, false, 29.54f, -2.33f)
                curveToRelative(30.9f, -5.06f, 57f, -18.06f, 77.58f, -38.65f)
                reflectiveCurveToRelative(33.59f, -46.68f, 38.65f, -77.58f)
                curveTo(237.84f, 91.93f, 235.64f, 68.42f, 233.06f, 53.18f)
                close()
                moveToRelative(-23.66f, 4f)
                arcTo(192f, 192f, 0f, false, true, 212f, 83.06f)
                lineTo(172.93f, 44f)
                arcToRelative(190.57f, 190.57f, 0f, false, true, 25.88f, 2.64f)
                arcTo(13f, 13f, 0f, false, true, 209.4f, 57.19f)
                close()
                moveTo(46.6f, 198.81f)
                arcTo(191.79f, 191.79f, 0f, false, true, 44f, 172.94f)
                lineTo(83.06f, 212f)
                arcToRelative(191.79f, 191.79f, 0f, false, true, -25.87f, -2.63f)
                arcTo(13f, 13f, 0f, false, true, 46.6f, 198.81f)
                close()
                moveToRelative(131.45f, -20.76f)
                curveToRelative(-11f, 11f, -31.31f, 26.16f, -63.2f, 31.83f)
                lineTo(46.12f, 141.15f)
                curveTo(51.79f, 109.26f, 67f, 88.93f, 78f, 78f)
                reflectiveCurveToRelative(31.3f, -26.16f, 63.2f, -31.83f)
                lineToRelative(68.73f, 68.73f)
                curveTo(204.21f, 146.74f, 189f, 167.07f, 178.05f, 178.05f)
                close()
                moveTo(164.49f, 91.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineTo(157f, 116f)
                lineToRelative(3.52f, 3.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(140f, 133f)
                lineToRelative(-7f, 7f)
                lineToRelative(3.52f, 3.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(116f, 157f)
                lineToRelative(-7.52f, 7.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(99f, 140f)
                lineToRelative(-3.52f, -3.51f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(116f, 123f)
                lineToRelative(7f, -7f)
                lineToRelative(-3.52f, -3.52f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(140f, 99f)
                lineToRelative(7.52f, -7.52f)
                arcTo(12f, 12f, 0f, false, true, 164.49f, 91.51f)
                close()
            }
        }.build()
        return _Football!!
    }

@Suppress("ObjectPropertyName")
private var _Football: ImageVector? = null
