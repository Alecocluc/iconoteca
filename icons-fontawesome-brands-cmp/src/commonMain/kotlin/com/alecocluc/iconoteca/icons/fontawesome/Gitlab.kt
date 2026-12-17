package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Gitlab: ImageVector
    get() {
        if (_Gitlab != null) {
            return _Gitlab!!
        }
        _Gitlab = ImageVector.Builder(
            name = "Gitlab",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(504f, 204.6f)
                lineToRelative(-0.7f, -1.8f)
                lineToRelative(-69.7f, -181.8f)
                curveToRelative(-1.4f, -3.6f, -3.9f, -6.6f, -7.2f, -8.6f)
                curveToRelative(-2.4f, -1.6f, -5.1f, -2.5f, -8f, -2.8f)
                reflectiveCurveToRelative(-5.7f, 0.1f, -8.4f, 1.1f)
                reflectiveCurveToRelative(-5.1f, 2.7f, -7.1f, 4.8f)
                curveToRelative(-1.9f, 2.1f, -3.3f, 4.7f, -4.1f, 7.4f)
                lineToRelative(-47f, 144f)
                lineToRelative(-190.5f, 0f)
                lineToRelative(-47.1f, -144f)
                curveToRelative(-0.8f, -2.8f, -2.2f, -5.3f, -4.1f, -7.4f)
                curveToRelative(-2f, -2.1f, -4.4f, -3.7f, -7.1f, -4.8f)
                curveToRelative(-2.6f, -1f, -5.5f, -1.4f, -8.4f, -1.1f)
                reflectiveCurveToRelative(-5.6f, 1.2f, -8f, 2.8f)
                curveToRelative(-3.2f, 2f, -5.8f, 5.1f, -7.2f, 8.6f)
                lineTo(9.8f, 202.8f)
                lineTo(9f, 204.6f)
                curveToRelative(-10f, 26.2f, -11.3f, 55f, -3.5f, 82f)
                curveToRelative(7.7f, 26.9f, 24f, 50.7f, 46.4f, 67.6f)
                lineToRelative(0.3f, 0.2f)
                lineToRelative(0.6f, 0.4f)
                lineToRelative(106f, 79.5f)
                curveToRelative(38.5f, 29.1f, 66.7f, 50.3f, 84.6f, 63.9f)
                curveToRelative(3.7f, 1.9f, 8.3f, 4.3f, 13f, 4.3f)
                reflectiveCurveToRelative(9.3f, -2.4f, 13f, -4.3f)
                curveToRelative(17.9f, -13.5f, 46.1f, -34.9f, 84.6f, -63.9f)
                lineToRelative(106.7f, -79.9f)
                lineToRelative(0.3f, -0.3f)
                curveToRelative(22.4f, -16.9f, 38.7f, -40.6f, 45.6f, -67.5f)
                curveToRelative(8.6f, -27f, 7.4f, -55.8f, -2.6f, -82f)
                close()
            }
        }.build()
        return _Gitlab!!
    }

@Suppress("ObjectPropertyName")
private var _Gitlab: ImageVector? = null
