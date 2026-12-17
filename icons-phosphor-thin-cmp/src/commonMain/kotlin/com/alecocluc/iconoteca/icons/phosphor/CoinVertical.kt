package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CoinVertical: ImageVector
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
            ) {
                moveTo(195.05f, 58.1f)
                curveTo(183.73f, 38.69f, 168.44f, 28f, 152f, 28f)
                horizontalLineTo(104f)
                curveTo(87.56f, 28f, 72.27f, 38.69f, 61f, 58.1f)
                curveTo(50f, 76.84f, 44f, 101.66f, 44f, 128f)
                reflectiveCurveToRelative(6f, 51.16f, 17f, 69.9f)
                curveTo(72.27f, 217.31f, 87.56f, 228f, 104f, 228f)
                horizontalLineToRelative(48f)
                curveToRelative(16.44f, 0f, 31.73f, -10.69f, 43.05f, -30.1f)
                curveTo(206f, 179.16f, 212f, 154.34f, 212f, 128f)
                reflectiveCurveTo(206f, 76.84f, 195.05f, 58.1f)
                close()
                moveTo(191.27f, 188f)
                horizontalLineTo(152.1f)
                curveToRelative(7.24f, -16.14f, 11.37f, -35.53f, 11.84f, -56f)
                horizontalLineToRelative(40f)
                curveTo(203.44f, 152.77f, 199f, 172.28f, 191.27f, 188f)
                close()
                moveToRelative(-27.33f, -64f)
                curveToRelative(-0.47f, -20.47f, -4.6f, -39.86f, -11.84f, -56f)
                horizontalLineToRelative(39.17f)
                curveToRelative(7.74f, 15.72f, 12.17f, 35.23f, 12.67f, 56f)
                close()
                moveTo(152f, 36f)
                curveToRelative(12.89f, 0f, 25.19f, 8.51f, 34.84f, 24f)
                horizontalLineTo(148.11f)
                curveToRelative(-0.35f, -0.63f, -0.7f, -1.28f, -1.06f, -1.9f)
                curveToRelative(-5.58f, -9.56f, -12.12f, -17f, -19.29f, -22.1f)
                close()
                moveTo(67.86f, 193.87f)
                curveTo(57.63f, 176.34f, 52f, 153f, 52f, 128f)
                reflectiveCurveToRelative(5.63f, -48.34f, 15.86f, -65.87f)
                curveTo(77.69f, 45.28f, 90.52f, 36f, 104f, 36f)
                reflectiveCurveToRelative(26.31f, 9.28f, 36.14f, 26.13f)
                curveTo(150.37f, 79.66f, 156f, 103.05f, 156f, 128f)
                reflectiveCurveToRelative(-5.63f, 48.34f, -15.86f, 65.87f)
                curveTo(130.31f, 210.72f, 117.48f, 220f, 104f, 220f)
                reflectiveCurveTo(77.69f, 210.72f, 67.86f, 193.87f)
                close()
                moveTo(152f, 220f)
                horizontalLineTo(127.76f)
                curveToRelative(7.17f, -5.09f, 13.71f, -12.54f, 19.29f, -22.1f)
                curveToRelative(0.36f, -0.62f, 0.71f, -1.27f, 1.06f, -1.9f)
                horizontalLineToRelative(38.73f)
                curveTo(177.19f, 211.49f, 164.89f, 220f, 152f, 220f)
                close()
            }
        }.build()
        return _CoinVertical!!
    }

@Suppress("ObjectPropertyName")
private var _CoinVertical: ImageVector? = null
