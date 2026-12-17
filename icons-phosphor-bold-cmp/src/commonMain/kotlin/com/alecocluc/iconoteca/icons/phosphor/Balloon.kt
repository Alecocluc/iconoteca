package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Balloon: ImageVector
    get() {
        if (_Balloon != null) {
            return _Balloon!!
        }
        _Balloon = ImageVector.Builder(
            name = "Balloon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 12f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, -92f, 92f)
                curveToRelative(0f, 24.53f, 9.55f, 50.13f, 26.19f, 70.22f)
                curveToRelative(10f, 12f, 21.56f, 21.07f, 34.05f, 26.76f)
                lineTo(85f, 227.27f)
                arcTo(12f, 12f, 0f, false, false, 96f, 244f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 11f, -16.73f)
                lineTo(159.76f, 201f)
                curveToRelative(12.49f, -5.69f, 24.08f, -14.73f, 34.05f, -26.76f)
                curveTo(210.45f, 154.13f, 220f, 128.53f, 220f, 104f)
                arcTo(92.1f, 92.1f, 0f, false, false, 128f, 12f)
                close()
                moveToRelative(13.8f, 208f)
                horizontalLineTo(114.2f)
                lineToRelative(5.35f, -12.49f)
                arcToRelative(73.1f, 73.1f, 0f, false, false, 16.9f, 0f)
                close()
                moveToRelative(33.53f, -61.09f)
                curveTo(161.93f, 175.09f, 145.12f, 184f, 128f, 184f)
                reflectiveCurveToRelative(-33.93f, -8.91f, -47.33f, -25.09f)
                curveTo(67.73f, 143.29f, 60f, 122.76f, 60f, 104f)
                arcToRelative(68f, 68f, 0f, false, true, 136f, 0f)
                curveTo(196f, 122.76f, 188.27f, 143.29f, 175.33f, 158.91f)
                close()
                moveToRelative(-6.34f, -47f)
                quadToRelative(-0.6f, 0.06f, -1.2f, 0.06f)
                arcToRelative(12f, 12f, 0f, false, true, -11.93f, -10.81f)
                arcToRelative(28f, 28f, 0f, false, false, -19.47f, -23.91f)
                arcToRelative(12f, 12f, 0f, true, true, 7.22f, -22.89f)
                arcToRelative(51.94f, 51.94f, 0f, false, true, 36.13f, 44.42f)
                arcTo(12f, 12f, 0f, false, true, 169f, 111.94f)
                close()
            }
        }.build()
        return _Balloon!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon: ImageVector? = null
