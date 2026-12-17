package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Crutch: ImageVector
    get() {
        if (_Crutch != null) {
            return _Crutch!!
        }
        _Crutch = ImageVector.Builder(
            name = "Crutch",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(297.4f, 9.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(160f, 160f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-1.4f, -1.4f)
                lineToRelative(-158.6f, 158.6f)
                curveToRelative(-18f, 18f, -42.4f, 28.1f, -67.9f, 28.1f)
                lineToRelative(-59f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, 3.4f, -22.6f, 9.4f)
                curveToRelative(-61.7f, 61.7f, -92.8f, 92.8f, -93.3f, 93.3f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(16f, -16f)
                lineToRelative(0f, 0f)
                lineToRelative(77.3f, -77.3f)
                curveToRelative(6f, -6f, 9.4f, -14.1f, 9.4f, -22.6f)
                lineToRelative(0f, -59f)
                curveToRelative(0f, -25.5f, 10.1f, -49.9f, 28.1f, -67.9f)
                lineTo(298.7f, 56f)
                lineTo(297.4f, 54.6f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                close()
                moveTo(344f, 101.3f)
                lineTo(261.3f, 184f)
                lineTo(328f, 250.7f)
                lineTo(410.7f, 168f)
                lineTo(344f, 101.3f)
                close()
                moveToRelative(-128f, 128f)
                lineToRelative(-30.6f, 30.6f)
                curveToRelative(-6f, 6f, -9.4f, 14.1f, -9.4f, 22.6f)
                lineToRelative(0f, 53.5f)
                lineToRelative(53.5f, 0f)
                curveToRelative(8.5f, 0f, 16.6f, -3.4f, 22.6f, -9.4f)
                lineTo(282.7f, 296f)
                lineTo(216f, 229.3f)
                close()
            }
        }.build()
        return _Crutch!!
    }

@Suppress("ObjectPropertyName")
private var _Crutch: ImageVector? = null
