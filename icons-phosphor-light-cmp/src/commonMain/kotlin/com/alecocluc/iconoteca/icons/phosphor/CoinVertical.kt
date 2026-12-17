package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CoinVertical: ImageVector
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
                moveTo(196.78f, 57.09f)
                curveTo(185.08f, 37f, 169.18f, 26f, 152f, 26f)
                horizontalLineTo(104f)
                curveTo(86.82f, 26f, 70.92f, 37f, 59.22f, 57.09f)
                curveTo(48.12f, 76.13f, 42f, 101.31f, 42f, 128f)
                reflectiveCurveToRelative(6.12f, 51.87f, 17.22f, 70.91f)
                curveTo(70.92f, 219f, 86.82f, 230f, 104f, 230f)
                horizontalLineToRelative(48f)
                curveToRelative(17.18f, 0f, 33.08f, -11f, 44.78f, -31.09f)
                curveToRelative(11.1f, -19f, 17.22f, -44.22f, 17.22f, -70.91f)
                reflectiveCurveTo(207.88f, 76.13f, 196.78f, 57.09f)
                close()
                moveToRelative(5.1f, 64.91f)
                horizontalLineToRelative(-36f)
                curveToRelative(-0.65f, -18.84f, -4.37f, -36.73f, -10.74f, -52f)
                horizontalLineTo(190f)
                curveTo(197.06f, 84.74f, 201.16f, 102.77f, 201.88f, 122f)
                close()
                moveTo(152f, 38f)
                curveToRelative(11.31f, 0f, 22.22f, 7.06f, 31.14f, 20f)
                horizontalLineTo(149.28f)
                lineToRelative(-0.5f, -0.91f)
                arcTo(76.8f, 76.8f, 0f, false, false, 133.49f, 38f)
                close()
                moveTo(69.58f, 192.86f)
                curveTo(59.54f, 175.63f, 54f, 152.6f, 54f, 128f)
                reflectiveCurveToRelative(5.54f, -47.63f, 15.58f, -64.86f)
                curveTo(79f, 46.93f, 91.26f, 38f, 104f, 38f)
                reflectiveCurveToRelative(25f, 8.93f, 34.42f, 25.14f)
                curveTo(148.46f, 80.37f, 154f, 103.4f, 154f, 128f)
                reflectiveCurveToRelative(-5.54f, 47.63f, -15.58f, 64.86f)
                curveTo(129f, 209.07f, 116.74f, 218f, 104f, 218f)
                reflectiveCurveTo(79f, 209.07f, 69.58f, 192.86f)
                close()
                moveTo(152f, 218f)
                horizontalLineTo(133.49f)
                arcToRelative(76.8f, 76.8f, 0f, false, false, 15.29f, -19.09f)
                lineToRelative(0.5f, -0.91f)
                horizontalLineToRelative(33.86f)
                curveTo(174.22f, 210.94f, 163.31f, 218f, 152f, 218f)
                close()
                moveToRelative(38f, -32f)
                horizontalLineTo(155.14f)
                curveToRelative(6.37f, -15.27f, 10.09f, -33.16f, 10.74f, -52f)
                horizontalLineToRelative(36f)
                curveTo(201.16f, 153.23f, 197.06f, 171.26f, 190f, 186f)
                close()
            }
        }.build()
        return _CoinVertical!!
    }

@Suppress("ObjectPropertyName")
private var _CoinVertical: ImageVector? = null
