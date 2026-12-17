package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Balloon: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(137.89f, 199.13f)
                horizontalLineToRelative(0f)
                lineTo(152f, 232f)
                horizontalLineTo(104f)
                lineToRelative(14.09f, -32.87f)
                horizontalLineToRelative(0f)
                curveTo(78.59f, 192.18f, 48f, 144.83f, 48f, 104f)
                arcToRelative(80f, 80f, 0f, false, true, 160f, 0f)
                curveTo(208f, 144.83f, 177.41f, 192.18f, 137.89f, 199.13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 16f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, 88f)
                curveToRelative(0f, 23.43f, 9.4f, 49.42f, 25.13f, 69.5f)
                curveToRelative(12.08f, 15.41f, 26.5f, 26f, 41.91f, 31.09f)
                lineTo(96.65f, 228.85f)
                arcTo(8f, 8f, 0f, false, false, 104f, 240f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 7.35f, -11.15f)
                lineTo(149f, 204.59f)
                curveToRelative(15.4f, -5.07f, 29.83f, -15.68f, 41.91f, -31.09f)
                curveTo(206.6f, 153.42f, 216f, 127.43f, 216f, 104f)
                arcTo(88.1f, 88.1f, 0f, false, false, 128f, 16f)
                close()
                moveToRelative(11.87f, 208f)
                horizontalLineTo(116.13f)
                lineToRelative(6.94f, -16.19f)
                curveToRelative(1.64f, 0.12f, 3.28f, 0.19f, 4.93f, 0.19f)
                reflectiveCurveToRelative(3.29f, -0.07f, 4.93f, -0.19f)
                close()
                moveToRelative(38.4f, -60.37f)
                curveTo(163.94f, 181.93f, 146.09f, 192f, 128f, 192f)
                reflectiveCurveToRelative(-35.94f, -10.07f, -50.27f, -28.37f)
                curveTo(64.12f, 146.27f, 56f, 124f, 56f, 104f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                curveTo(200f, 124f, 191.88f, 146.27f, 178.27f, 163.63f)
                close()
                moveToRelative(-1f, -59.74f)
                arcTo(8.52f, 8.52f, 0f, false, true, 176f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, -7.88f, -6.68f)
                arcToRelative(41.29f, 41.29f, 0f, false, false, -33.43f, -33.43f)
                arcToRelative(8f, 8f, 0f, true, true, 2.64f, -15.78f)
                arcToRelative(57.5f, 57.5f, 0f, false, true, 46.57f, 46.57f)
                arcTo(8f, 8f, 0f, false, true, 177.32f, 103.89f)
                close()
            }
        }.build()
        return _Balloon!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon: ImageVector? = null
