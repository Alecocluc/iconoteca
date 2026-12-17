package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Coin: ImageVector
    get() {
        if (_Coin != null) {
            return _Coin!!
        }
        _Coin = ImageVector.Builder(
            name = "Coin",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 104f)
                curveToRelative(0f, 24f, -40f, 48f, -104f, 48f)
                reflectiveCurveTo(24f, 128f, 24f, 104f)
                reflectiveCurveTo(64f, 56f, 128f, 56f)
                reflectiveCurveTo(232f, 80f, 232f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(207.58f, 63.84f)
                curveTo(186.85f, 53.48f, 159.33f, 48f, 128f, 48f)
                reflectiveCurveTo(69.15f, 53.48f, 48.42f, 63.84f)
                reflectiveCurveTo(16f, 88.78f, 16f, 104f)
                verticalLineToRelative(48f)
                curveToRelative(0f, 15.22f, 11.82f, 29.85f, 32.42f, 40.16f)
                reflectiveCurveTo(96.67f, 208f, 128f, 208f)
                reflectiveCurveToRelative(58.85f, -5.48f, 79.58f, -15.84f)
                reflectiveCurveTo(240f, 167.22f, 240f, 152f)
                verticalLineTo(104f)
                curveTo(240f, 88.78f, 228.18f, 74.15f, 207.58f, 63.84f)
                close()
                moveTo(128f, 64f)
                curveToRelative(62.64f, 0f, 96f, 23.23f, 96f, 40f)
                reflectiveCurveToRelative(-33.36f, 40f, -96f, 40f)
                reflectiveCurveToRelative(-96f, -23.23f, -96f, -40f)
                reflectiveCurveTo(65.36f, 64f, 128f, 64f)
                close()
                moveToRelative(-8f, 95.86f)
                verticalLineToRelative(32f)
                curveToRelative(-19f, -0.62f, -35f, -3.42f, -48f, -7.49f)
                verticalLineTo(153.05f)
                arcTo(203.43f, 203.43f, 0f, false, false, 120f, 159.86f)
                close()
                moveToRelative(16f, 0f)
                arcToRelative(203.43f, 203.43f, 0f, false, false, 48f, -6.81f)
                verticalLineToRelative(31.31f)
                curveToRelative(-13f, 4.07f, -29f, 6.87f, -48f, 7.49f)
                close()
                moveTo(32f, 152f)
                verticalLineTo(133.53f)
                arcToRelative(82.88f, 82.88f, 0f, false, false, 16.42f, 10.63f)
                curveToRelative(2.43f, 1.21f, 5f, 2.35f, 7.58f, 3.43f)
                verticalLineTo(178f)
                curveTo(40.17f, 170.16f, 32f, 160.29f, 32f, 152f)
                close()
                moveToRelative(168f, 26f)
                verticalLineTo(147.59f)
                curveToRelative(2.61f, -1.08f, 5.15f, -2.22f, 7.58f, -3.43f)
                arcTo(82.88f, 82.88f, 0f, false, false, 224f, 133.53f)
                verticalLineTo(152f)
                curveTo(224f, 160.29f, 215.83f, 170.16f, 200f, 178f)
                close()
            }
        }.build()
        return _Coin!!
    }

@Suppress("ObjectPropertyName")
private var _Coin: ImageVector? = null
