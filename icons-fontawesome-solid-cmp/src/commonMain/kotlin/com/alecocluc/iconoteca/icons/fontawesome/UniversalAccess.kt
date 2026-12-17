package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UniversalAccess: ImageVector
    get() {
        if (_UniversalAccess != null) {
            return _UniversalAccess!!
        }
        _UniversalAccess = ImageVector.Builder(
            name = "UniversalAccess",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(161.5f, -86.1f)
                curveToRelative(-12.2f, -5.2f, -26.3f, 0.4f, -31.5f, 12.6f)
                reflectiveCurveToRelative(0.4f, 26.3f, 12.6f, 31.5f)
                lineToRelative(11.9f, 5.1f)
                curveToRelative(17.3f, 7.4f, 35.2f, 12.9f, 53.6f, 16.3f)
                lineToRelative(0f, 50.1f)
                curveToRelative(0f, 4.3f, -0.7f, 8.6f, -2.1f, 12.6f)
                lineToRelative(-28.7f, 86.1f)
                curveToRelative(-4.2f, 12.6f, 2.6f, 26.2f, 15.2f, 30.4f)
                reflectiveCurveToRelative(26.2f, -2.6f, 30.4f, -15.2f)
                lineToRelative(24.4f, -73.2f)
                curveToRelative(1.3f, -3.8f, 4.8f, -6.4f, 8.8f, -6.4f)
                reflectiveCurveToRelative(7.6f, 2.6f, 8.8f, 6.4f)
                lineToRelative(24.4f, 73.2f)
                curveToRelative(4.2f, 12.6f, 17.8f, 19.4f, 30.4f, 15.2f)
                reflectiveCurveTo(339f, 397f, 334.8f, 384.4f)
                lineToRelative(-28.7f, -86.1f)
                curveToRelative(-1.4f, -4.1f, -2.1f, -8.3f, -2.1f, -12.6f)
                lineToRelative(0f, -50.1f)
                curveToRelative(18.4f, -3.5f, 36.3f, -8.9f, 53.6f, -16.3f)
                lineToRelative(11.9f, -5.1f)
                curveToRelative(12.2f, -5.2f, 17.8f, -19.3f, 12.6f, -31.5f)
                reflectiveCurveToRelative(-19.3f, -17.8f, -31.5f, -12.6f)
                lineTo(338.7f, 175f)
                curveToRelative(-26.1f, 11.2f, -54.2f, 17f, -82.7f, 17f)
                reflectiveCurveToRelative(-56.5f, -5.8f, -82.7f, -17f)
                lineToRelative(-11.9f, -5.1f)
                close()
                moveTo(256f, 160f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
            }
        }.build()
        return _UniversalAccess!!
    }

@Suppress("ObjectPropertyName")
private var _UniversalAccess: ImageVector? = null
