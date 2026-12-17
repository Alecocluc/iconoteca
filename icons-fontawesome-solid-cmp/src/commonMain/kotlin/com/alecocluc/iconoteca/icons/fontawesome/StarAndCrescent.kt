package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StarAndCrescent: ImageVector
    get() {
        if (_StarAndCrescent != null) {
            return _StarAndCrescent!!
        }
        _StarAndCrescent = ImageVector.Builder(
            name = "StarAndCrescent",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                curveToRelative(0f, -141.4f, 114.6f, -256f, 256f, -256f)
                curveToRelative(33f, 0f, 64.6f, 6.3f, 93.6f, 17.7f)
                curveToRelative(7.4f, 2.9f, 11.5f, 10.7f, 9.8f, 18.4f)
                reflectiveCurveToRelative(-8.8f, 13f, -16.7f, 12.4f)
                curveToRelative(-4.8f, -0.3f, -9.7f, -0.5f, -14.6f, -0.5f)
                curveToRelative(-114.9f, 0f, -208f, 93.1f, -208f, 208f)
                reflectiveCurveToRelative(93.1f, 208f, 208f, 208f)
                curveToRelative(4.9f, 0f, 9.8f, -0.2f, 14.6f, -0.5f)
                curveToRelative(7.9f, -0.5f, 15f, 4.7f, 16.7f, 12.4f)
                reflectiveCurveToRelative(-2.4f, 15.5f, -9.8f, 18.4f)
                curveTo(320.6f, 505.7f, 289f, 512f, 256f, 512f)
                curveTo(114.6f, 512f, 0f, 397.4f, 0f, 256f)
                close()
                moveTo(375.4f, 137.4f)
                curveToRelative(3.5f, -7.1f, 13.7f, -7.1f, 17.2f, 0f)
                lineToRelative(31.5f, 63.8f)
                curveToRelative(1.4f, 2.8f, 4.1f, 4.8f, 7.2f, 5.3f)
                lineToRelative(70.4f, 10.2f)
                curveToRelative(7.9f, 1.1f, 11f, 10.8f, 5.3f, 16.4f)
                lineToRelative(-50.9f, 49.6f)
                curveToRelative(-2.3f, 2.2f, -3.3f, 5.4f, -2.8f, 8.5f)
                lineToRelative(12f, 70.1f)
                curveToRelative(1.3f, 7.8f, -6.9f, 13.8f, -13.9f, 10.1f)
                lineToRelative(-63f, -33.1f)
                curveToRelative(-2.8f, -1.5f, -6.1f, -1.5f, -8.9f, 0f)
                lineToRelative(-63f, 33.1f)
                curveToRelative(-7f, 3.7f, -15.3f, -2.3f, -13.9f, -10.1f)
                lineToRelative(12f, -70.1f)
                curveToRelative(0.5f, -3.1f, -0.5f, -6.3f, -2.8f, -8.5f)
                lineTo(261f, 233.1f)
                curveToRelative(-5.7f, -5.6f, -2.6f, -15.2f, 5.3f, -16.4f)
                lineToRelative(70.4f, -10.2f)
                curveToRelative(3.1f, -0.5f, 5.8f, -2.4f, 7.2f, -5.3f)
                lineToRelative(31.5f, -63.8f)
                close()
            }
        }.build()
        return _StarAndCrescent!!
    }

@Suppress("ObjectPropertyName")
private var _StarAndCrescent: ImageVector? = null
