package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Coins: ImageVector
    get() {
        if (_Coins != null) {
            return _Coins!!
        }
        _Coins = ImageVector.Builder(
            name = "Coins",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 132f)
                curveToRelative(0f, 19.88f, -35.82f, 36f, -80f, 36f)
                curveToRelative(-19.6f, 0f, -37.56f, -3.17f, -51.47f, -8.44f)
                horizontalLineToRelative(0f)
                curveTo(146.76f, 156.85f, 176f, 142f, 176f, 124f)
                verticalLineTo(96.72f)
                horizontalLineToRelative(0f)
                curveTo(212.52f, 100.06f, 240f, 114.58f, 240f, 132f)
                close()
                moveTo(176f, 84f)
                curveToRelative(0f, -19.88f, -35.82f, -36f, -80f, -36f)
                reflectiveCurveTo(16f, 64.12f, 16f, 84f)
                reflectiveCurveToRelative(35.82f, 36f, 80f, 36f)
                reflectiveCurveTo(176f, 103.88f, 176f, 84f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 89.57f)
                verticalLineTo(84f)
                curveToRelative(0f, -25.08f, -37.83f, -44f, -88f, -44f)
                reflectiveCurveTo(8f, 58.92f, 8f, 84f)
                verticalLineToRelative(40f)
                curveToRelative(0f, 20.89f, 26.25f, 37.49f, 64f, 42.46f)
                verticalLineTo(172f)
                curveToRelative(0f, 25.08f, 37.83f, 44f, 88f, 44f)
                reflectiveCurveToRelative(88f, -18.92f, 88f, -44f)
                verticalLineTo(132f)
                curveTo(248f, 111.3f, 222.58f, 94.68f, 184f, 89.57f)
                close()
                moveTo(232f, 132f)
                curveToRelative(0f, 13.22f, -30.79f, 28f, -72f, 28f)
                curveToRelative(-3.73f, 0f, -7.43f, -0.13f, -11.08f, -0.37f)
                curveTo(170.49f, 151.77f, 184f, 139f, 184f, 124f)
                verticalLineTo(105.74f)
                curveTo(213.87f, 110.19f, 232f, 122.27f, 232f, 132f)
                close()
                moveTo(72f, 150.25f)
                verticalLineTo(126.46f)
                arcTo(183.74f, 183.74f, 0f, false, false, 96f, 128f)
                arcToRelative(183.74f, 183.74f, 0f, false, false, 24f, -1.54f)
                verticalLineToRelative(23.79f)
                arcTo(163f, 163f, 0f, false, true, 96f, 152f)
                arcTo(163f, 163f, 0f, false, true, 72f, 150.25f)
                close()
                moveToRelative(96f, -40.32f)
                verticalLineTo(124f)
                curveToRelative(0f, 8.39f, -12.41f, 17.4f, -32f, 22.87f)
                verticalLineTo(123.5f)
                curveTo(148.91f, 120.37f, 159.84f, 115.71f, 168f, 109.93f)
                close()
                moveTo(96f, 56f)
                curveToRelative(41.21f, 0f, 72f, 14.78f, 72f, 28f)
                reflectiveCurveToRelative(-30.79f, 28f, -72f, 28f)
                reflectiveCurveTo(24f, 97.22f, 24f, 84f)
                reflectiveCurveTo(54.79f, 56f, 96f, 56f)
                close()
                moveTo(24f, 124f)
                verticalLineTo(109.93f)
                curveToRelative(8.16f, 5.78f, 19.09f, 10.44f, 32f, 13.57f)
                verticalLineToRelative(23.37f)
                curveTo(36.41f, 141.4f, 24f, 132.39f, 24f, 124f)
                close()
                moveToRelative(64f, 48f)
                verticalLineToRelative(-4.17f)
                curveToRelative(2.63f, 0.1f, 5.29f, 0.17f, 8f, 0.17f)
                curveToRelative(3.88f, 0f, 7.67f, -0.13f, 11.39f, -0.35f)
                arcTo(121.92f, 121.92f, 0f, false, false, 120f, 171.41f)
                verticalLineToRelative(23.46f)
                curveTo(100.41f, 189.4f, 88f, 180.39f, 88f, 172f)
                close()
                moveToRelative(48f, 26.25f)
                verticalLineTo(174.4f)
                arcToRelative(179.48f, 179.48f, 0f, false, false, 24f, 1.6f)
                arcToRelative(183.74f, 183.74f, 0f, false, false, 24f, -1.54f)
                verticalLineToRelative(23.79f)
                arcToRelative(165.45f, 165.45f, 0f, false, true, -48f, 0f)
                close()
                moveToRelative(64f, -3.38f)
                verticalLineTo(171.5f)
                curveToRelative(12.91f, -3.13f, 23.84f, -7.79f, 32f, -13.57f)
                verticalLineTo(172f)
                curveTo(232f, 180.39f, 219.59f, 189.4f, 200f, 194.87f)
                close()
            }
        }.build()
        return _Coins!!
    }

@Suppress("ObjectPropertyName")
private var _Coins: ImageVector? = null
