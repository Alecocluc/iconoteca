package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CoinVertical: ImageVector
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
                moveTo(152f, 20f)
                horizontalLineTo(104f)
                curveTo(65.87f, 20f, 36f, 67.44f, 36f, 128f)
                reflectiveCurveToRelative(29.87f, 108f, 68f, 108f)
                horizontalLineToRelative(48f)
                curveToRelative(38.13f, 0f, 68f, -47.44f, 68f, -108f)
                reflectiveCurveTo(190.13f, 20f, 152f, 20f)
                close()
                moveToRelative(37.21f, 152f)
                horizontalLineToRelative(-22.9f)
                arcToRelative(162.62f, 162.62f, 0f, false, false, 5.29f, -32f)
                horizontalLineToRelative(23.93f)
                arcTo(133.22f, 133.22f, 0f, false, true, 189.21f, 172f)
                close()
                moveTo(171.6f, 116f)
                arcToRelative(162.62f, 162.62f, 0f, false, false, -5.29f, -32f)
                horizontalLineToRelative(22.9f)
                arcToRelative(133.22f, 133.22f, 0f, false, true, 6.32f, 32f)
                close()
                moveToRelative(5.63f, -56f)
                horizontalLineToRelative(-20f)
                arcToRelative(98.26f, 98.26f, 0f, false, false, -10f, -16f)
                horizontalLineTo(152f)
                curveTo(157.37f, 44f, 167.25f, 46.25f, 177.23f, 60f)
                close()
                moveTo(74.77f, 189.84f)
                curveTo(65.24f, 173.51f, 60f, 151.55f, 60f, 128f)
                reflectiveCurveToRelative(5.24f, -45.51f, 14.77f, -61.84f)
                curveTo(86f, 46.88f, 97.91f, 44f, 104f, 44f)
                reflectiveCurveToRelative(18f, 2.88f, 29.23f, 22.16f)
                curveTo(142.76f, 82.49f, 148f, 104.45f, 148f, 128f)
                reflectiveCurveToRelative(-5.24f, 45.51f, -14.77f, 61.84f)
                curveTo(122f, 209.12f, 110.09f, 212f, 104f, 212f)
                reflectiveCurveTo(86f, 209.12f, 74.77f, 189.84f)
                close()
                moveTo(152f, 212f)
                horizontalLineToRelative(-4.79f)
                arcToRelative(98.26f, 98.26f, 0f, false, false, 10f, -16f)
                horizontalLineToRelative(20f)
                curveTo(167.25f, 209.75f, 157.37f, 212f, 152f, 212f)
                close()
            }
        }.build()
        return _CoinVertical!!
    }

@Suppress("ObjectPropertyName")
private var _CoinVertical: ImageVector? = null
