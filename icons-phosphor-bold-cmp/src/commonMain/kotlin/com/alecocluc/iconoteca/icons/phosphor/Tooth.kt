package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tooth: ImageVector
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
                moveTo(172.46f, 83.15f)
                lineTo(160.31f, 88f)
                lineToRelative(12.15f, 4.85f)
                arcToRelative(12f, 12f, 0f, true, true, -8.92f, 22.29f)
                lineTo(128f, 100.93f)
                lineTo(92.46f, 115.15f)
                arcToRelative(12f, 12f, 0f, false, true, -8.92f, -22.29f)
                lineTo(95.69f, 88f)
                lineTo(83.54f, 83.15f)
                arcToRelative(12f, 12f, 0f, false, true, 8.92f, -22.29f)
                lineTo(128f, 75.08f)
                lineToRelative(35.54f, -14.22f)
                arcToRelative(12f, 12f, 0f, false, true, 8.92f, 22.29f)
                close()
                moveTo(228f, 79.75f)
                curveToRelative(0.08f, 76.45f, -25.2f, 135.68f, -49f, 152.59f)
                arcToRelative(20f, 20f, 0f, false, true, -31.44f, -14.92f)
                curveToRelative(-0.67f, -9.06f, -2.33f, -22f, -6.46f, -32.23f)
                curveTo(135.76f, 172f, 129.92f, 172f, 128f, 172f)
                curveToRelative(-7.76f, 0f, -11.77f, 9.92f, -13.08f, 13.18f)
                curveToRelative(-4.13f, 10.22f, -5.79f, 23.17f, -6.46f, 32.23f)
                arcTo(20f, 20f, 0f, false, true, 88.51f, 236f)
                arcTo(19.86f, 19.86f, 0f, false, true, 77f, 232.34f)
                curveTo(53.2f, 215.43f, 27.92f, 156.2f, 28f, 79.75f)
                arcTo(60f, 60f, 0f, false, true, 88f, 20f)
                horizontalLineToRelative(80f)
                arcTo(60f, 60f, 0f, false, true, 228f, 79.75f)
                close()
                moveToRelative(-24f, 0f)
                arcTo(36f, 36f, 0f, false, false, 168f, 44f)
                horizontalLineTo(88f)
                arcTo(36f, 36f, 0f, false, false, 52f, 79.78f)
                curveToRelative(-0.06f, 61.09f, 17.83f, 109.52f, 33.3f, 127.66f)
                curveTo(91.24f, 156f, 114.32f, 148f, 128f, 148f)
                reflectiveCurveToRelative(36.76f, 8f, 42.7f, 59.43f)
                curveTo(186.17f, 189.31f, 204.06f, 140.88f, 204f, 79.78f)
                close()
            }
        }.build()
        return _Tooth!!
    }

@Suppress("ObjectPropertyName")
private var _Tooth: ImageVector? = null
