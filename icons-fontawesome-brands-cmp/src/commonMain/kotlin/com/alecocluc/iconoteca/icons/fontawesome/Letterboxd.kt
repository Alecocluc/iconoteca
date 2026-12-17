package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Letterboxd: ImageVector
    get() {
        if (_Letterboxd != null) {
            return _Letterboxd!!
        }
        _Letterboxd = ImageVector.Builder(
            name = "Letterboxd",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(521.3f, 128f)
                curveTo(586.9f, 128f, 640f, 181.1f, 640f, 246.6f)
                reflectiveCurveTo(586.9f, 365.2f, 521.3f, 365.2f)
                curveToRelative(-42.5f, 0f, -79.7f, -22.3f, -100.7f, -55.8f)
                curveToRelative(11.4f, -18.2f, 18f, -39.7f, 18f, -62.8f)
                reflectiveCurveToRelative(-6.6f, -44.6f, -18f, -62.8f)
                lineToRelative(0.8f, -1.2f)
                curveToRelative(20.8f, -32.3f, 56.8f, -53.9f, 97.9f, -54.6f)
                lineToRelative(2f, 0f)
                close()
                moveTo(320f, 128f)
                curveToRelative(42.5f, 0f, 79.7f, 22.3f, 100.7f, 55.8f)
                curveToRelative(-11.4f, 18.2f, -18f, 39.7f, -18f, 62.8f)
                reflectiveCurveToRelative(6.6f, 44.6f, 18f, 62.8f)
                lineToRelative(-0.8f, 1.2f)
                curveToRelative(-20.8f, 32.3f, -56.8f, 53.9f, -97.9f, 54.6f)
                lineToRelative(-2f, 0f)
                curveToRelative(-42.5f, 0f, -79.7f, -22.3f, -100.7f, -55.8f)
                curveToRelative(11.4f, -18.2f, 18f, -39.7f, 18f, -62.8f)
                reflectiveCurveToRelative(-6.6f, -44.6f, -18f, -62.8f)
                lineToRelative(0.8f, -1.2f)
                curveToRelative(20.8f, -32.3f, 56.8f, -53.9f, 97.9f, -54.6f)
                lineToRelative(2f, 0f)
                close()
                moveToRelative(-201.3f, 0f)
                curveToRelative(42.5f, 0f, 79.7f, 22.3f, 100.7f, 55.8f)
                curveToRelative(-11.4f, 18.2f, -18f, 39.7f, -18f, 62.8f)
                reflectiveCurveToRelative(6.6f, 44.6f, 18f, 62.8f)
                lineToRelative(-0.8f, 1.2f)
                curveToRelative(-20.8f, 32.3f, -56.8f, 53.9f, -97.9f, 54.6f)
                lineToRelative(-2f, 0f)
                curveTo(53.1f, 365.1f, 0f, 312.1f, 0f, 246.6f)
                reflectiveCurveTo(53.1f, 128f, 118.7f, 128f)
                close()
            }
        }.build()
        return _Letterboxd!!
    }

@Suppress("ObjectPropertyName")
private var _Letterboxd: ImageVector? = null
