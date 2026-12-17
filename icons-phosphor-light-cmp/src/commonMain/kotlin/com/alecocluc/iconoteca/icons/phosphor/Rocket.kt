package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 224f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 150f, 224f)
                close()
                moveTo(128f, 110f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 110f)
                close()
                moveToRelative(93.67f, 45.4f)
                lineTo(209.31f, 211f)
                arcTo(14f, 14f, 0f, false, true, 187f, 219f)
                lineToRelative(-27.79f, -21f)
                horizontalLineTo(96.82f)
                lineTo(69f, 219f)
                arcToRelative(14f, 14f, 0f, false, true, -22.34f, -8f)
                lineTo(34.33f, 155.4f)
                arcToRelative(14.06f, 14.06f, 0f, false, true, 2.91f, -12f)
                lineToRelative(29f, -34.76f)
                arcToRelative(121.28f, 121.28f, 0f, false, true, 8.48f, -36.71f)
                curveToRelative(12.72f, -31.88f, 35.52f, -51.88f, 44.73f, -59f)
                arcToRelative(14f, 14f, 0f, false, true, 17.16f, 0f)
                curveToRelative(9.21f, 7.12f, 32f, 27.12f, 44.73f, 59f)
                arcToRelative(121.28f, 121.28f, 0f, false, true, 8.48f, 36.71f)
                lineToRelative(29f, 34.76f)
                arcTo(14.06f, 14.06f, 0f, false, true, 221.67f, 155.4f)
                close()
                moveTo(98.26f, 186f)
                horizontalLineToRelative(59.48f)
                curveToRelative(21.93f, -38.46f, 26.12f, -75.33f, 12.43f, -109.62f)
                curveToRelative(-11.95f, -30f, -34.35f, -48.87f, -40.93f, -54f)
                arcToRelative(2f, 2f, 0f, false, false, -2.48f, 0f)
                curveToRelative(-6.58f, 5.09f, -29f, 24f, -40.93f, 54f)
                curveTo(72.14f, 110.67f, 76.33f, 147.54f, 98.26f, 186f)
                close()
                moveTo(87f, 190.4f)
                curveToRelative(-12f, -21.49f, -18.9f, -42.6f, -20.62f, -63.19f)
                lineTo(46.46f, 151.08f)
                arcToRelative(2f, 2f, 0f, false, false, -0.42f, 1.71f)
                lineToRelative(12.37f, 55.64f)
                arcToRelative(2f, 2f, 0f, false, false, 3.2f, 1.13f)
                lineToRelative(0.13f, -0.11f)
                close()
                moveToRelative(122.57f, -39.32f)
                lineToRelative(-19.89f, -23.87f)
                curveToRelative(-1.72f, 20.59f, -8.6f, 41.7f, -20.62f, 63.19f)
                lineToRelative(25.23f, 19f)
                lineToRelative(0.13f, 0.11f)
                arcToRelative(2f, 2f, 0f, false, false, 3.2f, -1.13f)
                lineTo(210f, 152.79f)
                arcTo(2f, 2f, 0f, false, false, 209.54f, 151.08f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
