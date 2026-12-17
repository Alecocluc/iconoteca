package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CarOn: ImageVector
    get() {
        if (_CarOn != null) {
            return _CarOn!!
        }
        _CarOn = ImageVector.Builder(
            name = "CarOn",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, -8f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(200f, -21.3f, 200f, -8f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -64f)
                close()
                moveTo(145.3f, 208f)
                lineToRelative(157.5f, 0f)
                curveToRelative(6.7f, 0f, 12.6f, 4.1f, 15f, 10.4f)
                lineToRelative(26.1f, 69.6f)
                lineToRelative(-239.6f, 0f)
                lineToRelative(26.1f, -69.6f)
                curveToRelative(2.3f, -6.2f, 8.3f, -10.4f, 15f, -10.4f)
                close()
                moveTo(34f, 292.8f)
                lineToRelative(-1.3f, 3.4f)
                curveTo(13.2f, 307.1f, 0f, 328f, 0f, 352f)
                lineTo(0f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(16f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(288f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(16f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -24f, -13.2f, -44.9f, -32.8f, -55.9f)
                lineToRelative(-1.3f, -3.4f)
                lineToRelative(-36.3f, -96.9f)
                curveToRelative(-11.7f, -31.2f, -41.6f, -51.9f, -74.9f, -51.9f)
                lineToRelative(-157.5f, 0f)
                curveToRelative(-33.3f, 0f, -63.2f, 20.7f, -74.9f, 51.9f)
                lineTo(34f, 292.8f)
                close()
                moveTo(96f, 336f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(224f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveTo(7f, 7f)
                curveTo(-2.3f, 16.4f, -2.3f, 31.6f, 7f, 41f)
                lineTo(55f, 89f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveTo(98.3f, 64.4f, 89f, 55f)
                lineTo(41f, 7f)
                curveTo(31.6f, -2.3f, 16.4f, -2.3f, 7f, 7f)
                close()
                moveTo(407f, 7f)
                lineTo(359f, 55f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(48f, -48f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveTo(416.4f, -2.3f, 407f, 7f)
                close()
            }
        }.build()
        return _CarOn!!
    }

@Suppress("ObjectPropertyName")
private var _CarOn: ImageVector? = null
