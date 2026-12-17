package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Lemon: ImageVector
    get() {
        if (_Lemon != null) {
            return _Lemon!!
        }
        _Lemon = ImageVector.Builder(
            name = "Lemon",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                curveToRelative(-6.6f, 0f, -13f, 1f, -19f, 2.9f)
                curveToRelative(-22.5f, 7f, -48.1f, 14.9f, -71f, 9f)
                curveToRelative(-75.2f, -19.1f, -156.4f, 11f, -213.7f, 68.3f)
                reflectiveCurveTo(-7.2f, 250.8f, 11.9f, 326f)
                curveToRelative(5.8f, 22.9f, -2f, 48.4f, -9f, 71f)
                curveToRelative(-1.9f, 6f, -2.9f, 12.4f, -2.9f, 19f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                curveToRelative(6.6f, 0f, 13f, -1f, 19.1f, -2.9f)
                curveToRelative(22.5f, -7f, 48.1f, -14.9f, 71f, -9f)
                curveToRelative(75.2f, 19.1f, 156.4f, -11f, 213.7f, -68.3f)
                reflectiveCurveTo(455.2f, 261.2f, 436.1f, 186f)
                curveToRelative(-5.8f, -22.9f, 2f, -48.4f, 9f, -71f)
                curveToRelative(1.9f, -6f, 2.9f, -12.4f, 2.9f, -19.1f)
                close()
                moveTo(222.7f, 143f)
                curveToRelative(-52f, 15.2f, -96.5f, 59.7f, -111.7f, 111.7f)
                curveToRelative(-3.7f, 12.7f, -17.1f, 20f, -29.8f, 16.3f)
                reflectiveCurveTo(61.2f, 254f, 65f, 241.3f)
                curveToRelative(19.8f, -67.7f, 76.6f, -124.5f, 144.3f, -144.3f)
                curveToRelative(12.7f, -3.7f, 26.1f, 3.6f, 29.8f, 16.3f)
                reflectiveCurveToRelative(-3.6f, 26.1f, -16.3f, 29.8f)
                close()
            }
        }.build()
        return _Lemon!!
    }

@Suppress("ObjectPropertyName")
private var _Lemon: ImageVector? = null
