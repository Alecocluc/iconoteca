package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tooth: ImageVector
    get() {
        if (_Tooth != null) {
            return _Tooth!!
        }
        _Tooth = ImageVector.Builder(
            name = "Tooth",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170.23f, 69.57f)
                lineTo(144.16f, 80f)
                lineToRelative(26.07f, 10.43f)
                arcToRelative(6f, 6f, 0f, true, true, -4.46f, 11.14f)
                lineTo(128f, 86.46f)
                lineTo(90.23f, 101.57f)
                arcToRelative(6f, 6f, 0f, false, true, -7.8f, -3.35f)
                arcToRelative(6f, 6f, 0f, false, true, 3.34f, -7.79f)
                lineTo(111.84f, 80f)
                lineTo(85.77f, 69.57f)
                arcToRelative(6f, 6f, 0f, false, true, 4.46f, -11.14f)
                lineTo(128f, 73.53f)
                lineToRelative(37.77f, -15.1f)
                arcToRelative(6f, 6f, 0f, true, true, 4.46f, 11.14f)
                close()
                moveTo(222f, 79.75f)
                curveToRelative(0f, 42.45f, -7.91f, 74.9f, -14.59f, 94.64f)
                curveToRelative(-8.59f, 25.41f, -20.22f, 44.74f, -31.91f, 53f)
                arcToRelative(13.7f, 13.7f, 0f, false, true, -13.94f, 1.23f)
                arcToRelative(14.1f, 14.1f, 0f, false, true, -8f, -11.69f)
                curveToRelative(-1.13f, -15.33f, -5.87f, -51f, -25.52f, -51f)
                reflectiveCurveToRelative(-24.39f, 35.64f, -25.52f, 51f)
                arcToRelative(14.1f, 14.1f, 0f, false, true, -14f, 13f)
                arcToRelative(13.69f, 13.69f, 0f, false, true, -8f, -2.58f)
                curveToRelative(-11.69f, -8.29f, -23.32f, -27.62f, -31.91f, -53f)
                curveTo(41.91f, 154.65f, 34f, 122.2f, 34f, 79.75f)
                arcTo(54f, 54f, 0f, false, true, 88f, 26f)
                horizontalLineToRelative(80f)
                arcTo(54f, 54f, 0f, false, true, 222f, 79.75f)
                close()
                moveToRelative(-12f, 0f)
                arcTo(42f, 42f, 0f, false, false, 168f, 38f)
                horizontalLineTo(88f)
                arcTo(42f, 42f, 0f, false, false, 46f, 79.76f)
                curveToRelative(-0.07f, 73.93f, 24.69f, 126f, 41.44f, 137.88f)
                arcToRelative(1.77f, 1.77f, 0f, false, false, 1.88f, 0.15f)
                arcToRelative(2f, 2f, 0f, false, false, 1.19f, -1.71f)
                curveTo(93.46f, 176f, 106.77f, 154f, 128f, 154f)
                reflectiveCurveToRelative(34.54f, 22f, 37.49f, 62.09f)
                arcToRelative(2f, 2f, 0f, false, false, 1.19f, 1.71f)
                arcToRelative(1.77f, 1.77f, 0f, false, false, 1.88f, -0.15f)
                curveTo(185.31f, 205.74f, 210.07f, 153.69f, 210f, 79.76f)
                close()
            }
        }.build()
        return _Tooth!!
    }

@Suppress("ObjectPropertyName")
private var _Tooth: ImageVector? = null
