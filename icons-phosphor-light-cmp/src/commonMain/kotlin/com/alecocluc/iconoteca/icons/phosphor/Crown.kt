package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Crown: ImageVector
    get() {
        if (_Crown != null) {
            return _Crown!!
        }
        _Crown = ImageVector.Builder(
            name = "Crown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.52f, 77.7f)
                arcToRelative(10.07f, 10.07f, 0f, false, false, -11.12f, -1.42f)
                lineToRelative(-51.87f, 25.86f)
                lineTo(136.66f, 30.89f)
                arcToRelative(10.11f, 10.11f, 0f, false, false, -17.32f, 0f)
                lineTo(76.47f, 102.14f)
                lineTo(24.62f, 76.29f)
                arcTo(10.1f, 10.1f, 0f, false, false, 10.52f, 88.5f)
                lineToRelative(37f, 113.36f)
                arcToRelative(6f, 6f, 0f, false, false, 8.77f, 3.3f)
                curveToRelative(0.07f, 0f, 6.56f, -3.84f, 18.6f, -7.58f)
                curveTo(86f, 194.12f, 104.21f, 190f, 128f, 190f)
                reflectiveCurveToRelative(42f, 4.12f, 53.12f, 7.58f)
                curveToRelative(12f, 3.74f, 18.53f, 7.54f, 18.58f, 7.57f)
                arcToRelative(6f, 6f, 0f, false, false, 8.78f, -3.29f)
                lineToRelative(37f, -113.34f)
                arcTo(10f, 10f, 0f, false, false, 242.52f, 77.7f)
                close()
                moveTo(199.23f, 191.53f)
                curveToRelative(-11f, -4.92f, -35.4f, -13.53f, -71.23f, -13.53f)
                reflectiveCurveToRelative(-60.23f, 8.61f, -71.23f, 13.53f)
                lineTo(23.32f, 89.05f)
                lineToRelative(49.35f, 24.6f)
                arcToRelative(10.16f, 10.16f, 0f, false, false, 13.18f, -3.83f)
                lineToRelative(42.15f, -70f)
                lineToRelative(42.15f, 70.05f)
                arcToRelative(10.17f, 10.17f, 0f, false, false, 13.17f, 3.83f)
                lineToRelative(49.36f, -24.61f)
                close()
                moveToRelative(-25.32f, -35.08f)
                arcToRelative(6f, 6f, 0f, false, true, -5.9f, 5f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, -1f, -0.09f)
                arcToRelative(230.26f, 230.26f, 0f, false, false, -77.92f, 0f)
                arcTo(6f, 6f, 0f, false, true, 87f, 149.5f)
                arcToRelative(242.36f, 242.36f, 0f, false, true, 82.08f, 0f)
                arcTo(6f, 6f, 0f, false, true, 173.91f, 156.45f)
                close()
            }
        }.build()
        return _Crown!!
    }

@Suppress("ObjectPropertyName")
private var _Crown: ImageVector? = null
