package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CoinVertical: ImageVector
    get() {
        if (_CoinVertical != null) {
            return _CoinVertical!!
        }
        _CoinVertical = ImageVector.Builder(
            name = "CoinVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 128f)
                curveToRelative(0f, 53f, -25.07f, 96f, -56f, 96f)
                reflectiveCurveToRelative(-56f, -43f, -56f, -96f)
                reflectiveCurveToRelative(25.07f, -96f, 56f, -96f)
                reflectiveCurveTo(160f, 75f, 160f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.51f, 56.09f)
                curveTo(186.44f, 35.4f, 169.92f, 24f, 152f, 24f)
                horizontalLineTo(104f)
                curveTo(86.08f, 24f, 69.56f, 35.4f, 57.49f, 56.09f)
                curveTo(46.21f, 75.42f, 40f, 101f, 40f, 128f)
                reflectiveCurveToRelative(6.21f, 52.58f, 17.49f, 71.91f)
                curveTo(69.56f, 220.6f, 86.08f, 232f, 104f, 232f)
                horizontalLineToRelative(48f)
                curveToRelative(17.92f, 0f, 34.44f, -11.4f, 46.51f, -32.09f)
                curveTo(209.79f, 180.58f, 216f, 155f, 216f, 128f)
                reflectiveCurveTo(209.79f, 75.42f, 198.51f, 56.09f)
                close()
                moveTo(199.79f, 120f)
                horizontalLineToRelative(-32f)
                arcToRelative(152.78f, 152.78f, 0f, false, false, -9.68f, -48f)
                horizontalLineTo(188.7f)
                curveTo(194.82f, 85.38f, 198.86f, 102f, 199.79f, 120f)
                close()
                moveToRelative(-20.6f, -64f)
                horizontalLineTo(150.46f)
                arcToRelative(83.13f, 83.13f, 0f, false, false, -12f, -16f)
                horizontalLineTo(152f)
                curveTo(162f, 40f, 171.4f, 46f, 179.19f, 56f)
                close()
                moveTo(56f, 128f)
                curveToRelative(0f, -47.7f, 22f, -88f, 48f, -88f)
                reflectiveCurveToRelative(48f, 40.3f, 48f, 88f)
                reflectiveCurveToRelative(-22f, 88f, -48f, 88f)
                reflectiveCurveTo(56f, 175.7f, 56f, 128f)
                close()
                moveToRelative(96f, 88f)
                horizontalLineTo(138.49f)
                arcToRelative(83.13f, 83.13f, 0f, false, false, 12f, -16f)
                horizontalLineToRelative(28.73f)
                curveTo(171.4f, 210f, 162f, 216f, 152f, 216f)
                close()
                moveToRelative(36.7f, -32f)
                horizontalLineTo(158.12f)
                arcToRelative(152.78f, 152.78f, 0f, false, false, 9.68f, -48f)
                horizontalLineToRelative(32f)
                curveTo(198.86f, 154f, 194.82f, 170.62f, 188.7f, 184f)
                close()
            }
        }.build()
        return _CoinVertical!!
    }

@Suppress("ObjectPropertyName")
private var _CoinVertical: ImageVector? = null
