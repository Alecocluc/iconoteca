package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Guitar: ImageVector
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
                moveTo(92.49f, 187.5f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, 17f)
                lineToRelative(-24f, -24f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                close()
                moveTo(112f, 120f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 112f, 120f)
                close()
                moveTo(252.49f, 60.48f)
                arcToRelative(12f, 12f, 0f, false, true, -14.12f, 2.12f)
                lineTo(182f, 119f)
                arcToRelative(73.13f, 73.13f, 0f, false, true, 5.36f, 18.68f)
                curveToRelative(2.51f, 17.58f, -2.2f, 33.35f, -13.27f, 44.42f)
                arcToRelative(46.11f, 46.11f, 0f, false, true, -15.73f, 10.29f)
                arcToRelative(4.32f, 4.32f, 0f, false, false, -2.39f, 4f)
                curveToRelative(-0.53f, 15.61f, -6.16f, 29.22f, -16.28f, 39.34f)
                curveTo(129f, 246.37f, 114.5f, 252f, 98.13f, 252f)
                arcToRelative(76.73f, 76.73f, 0f, false, true, -10.77f, -0.78f)
                curveToRelative(-19.47f, -2.78f, -38.73f, -12.85f, -54.23f, -28.35f)
                reflectiveCurveTo(7.56f, 188.11f, 4.78f, 168.64f)
                curveToRelative(-3f, -20.75f, 2.56f, -39.34f, 15.55f, -52.33f)
                curveTo(30.45f, 106.19f, 44.06f, 100.56f, 59.67f, 100f)
                arcToRelative(4.32f, 4.32f, 0f, false, false, 4f, -2.39f)
                arcTo(46.11f, 46.11f, 0f, false, true, 73.93f, 81.91f)
                curveTo(85f, 70.84f, 100.77f, 66.13f, 118.35f, 68.64f)
                arcTo(73.13f, 73.13f, 0f, false, true, 137f, 74f)
                lineTo(193.4f, 17.63f)
                arcTo(12f, 12f, 0f, false, true, 212.49f, 3.51f)
                lineToRelative(40f, 40f)
                arcTo(12f, 12f, 0f, false, true, 252.49f, 60.48f)
                close()
                moveTo(221f, 46f)
                lineTo(210f, 35f)
                lineTo(191f, 54f)
                lineToRelative(11f, 11f)
                close()
                moveToRelative(-74.31f, 63.28f)
                curveTo(135.53f, 98.09f, 121.39f, 92f, 109.34f, 92f)
                curveToRelative(-7.29f, 0f, -13.81f, 2.21f, -18.44f, 6.85f)
                arcTo(22.16f, 22.16f, 0f, false, false, 86f, 106.47f)
                arcTo(28.23f, 28.23f, 0f, false, true, 60.48f, 124f)
                horizontalLineToRelative(0f)
                curveToRelative(-6.57f, 0.22f, -15.93f, 2f, -23.18f, 9.26f)
                curveToRelative(-7.52f, 7.52f, -10.63f, 18.87f, -8.76f, 32f)
                curveToRelative(2.05f, 14.37f, 9.71f, 28.81f, 21.56f, 40.66f)
                reflectiveCurveToRelative(26.29f, 19.51f, 40.66f, 21.56f)
                curveToRelative(13.09f, 1.87f, 24.44f, -1.24f, 32f, -8.76f)
                curveToRelative(7.25f, -7.25f, 9f, -16.61f, 9.26f, -23.18f)
                arcTo(28.23f, 28.23f, 0f, false, true, 149.53f, 170f)
                arcToRelative(22.16f, 22.16f, 0f, false, false, 7.59f, -4.94f)
                curveTo(169.43f, 152.79f, 164.67f, 127.23f, 146.72f, 109.28f)
                close()
                moveTo(169f, 98.07f)
                lineTo(185f, 82f)
                lineTo(174f, 71f)
                lineTo(157.93f, 87f)
                curveToRelative(2f, 1.67f, 3.9f, 3.42f, 5.76f, 5.27f)
                reflectiveCurveTo(167.29f, 96.09f, 169f, 98.07f)
                close()
            }
        }.build()
        return _Guitar!!
    }

@Suppress("ObjectPropertyName")
private var _Guitar: ImageVector? = null
