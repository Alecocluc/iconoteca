package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PencilRuler: ImageVector
    get() {
        if (_PencilRuler != null) {
            return _PencilRuler!!
        }
        _PencilRuler = ImageVector.Builder(
            name = "PencilRuler",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(404f, 0f)
                curveToRelative(19.2f, 0f, 37.6f, 7.6f, 51.1f, 21.2f)
                lineToRelative(35.7f, 35.7f)
                curveTo(504.4f, 70.4f, 512f, 88.8f, 512f, 108f)
                reflectiveCurveToRelative(-7.6f, 37.6f, -21.2f, 51.1f)
                lineTo(445.9f, 204f)
                lineTo(308f, 66.1f)
                lineTo(352.9f, 21.2f)
                curveTo(366.4f, 7.6f, 384.8f, 0f, 404f, 0f)
                close()
                moveTo(58.9f, 315.1f)
                lineTo(274.1f, 100f)
                lineTo(412f, 237.9f)
                lineTo(196.9f, 453.1f)
                curveToRelative(-10.7f, 10.7f, -24.1f, 18.5f, -38.7f, 22.6f)
                lineTo(30.4f, 511.1f)
                curveToRelative(-8.3f, 2.3f, -17.3f, 0f, -23.4f, -6.2f)
                reflectiveCurveToRelative(-8.5f, -15.1f, -6.2f, -23.4f)
                lineTo(36.4f, 353.8f)
                curveToRelative(4.1f, -14.6f, 11.8f, -27.9f, 22.6f, -38.7f)
                close()
                moveTo(225.4f, 80.8f)
                lineTo(80.8f, 225.4f)
                lineTo(11.7f, 156.3f)
                curveToRelative(-15.6f, -15.6f, -15.6f, -40.9f, 0f, -56.6f)
                lineToRelative(88f, -88f)
                curveToRelative(15.6f, -15.6f, 40.9f, -15.6f, 56.6f, 0f)
                lineToRelative(5.9f, 5.9f)
                lineToRelative(-56.3f, 56.3f)
                curveToRelative(-7.8f, 7.8f, -7.8f, 20.5f, 0f, 28.3f)
                reflectiveCurveToRelative(20.5f, 7.8f, 28.3f, 0f)
                lineToRelative(56.3f, -56.3f)
                lineToRelative(34.9f, 34.9f)
                close()
                moveTo(431.2f, 286.6f)
                lineToRelative(34.9f, 34.9f)
                lineToRelative(-56.3f, 56.3f)
                curveToRelative(-7.8f, 7.8f, -7.8f, 20.5f, 0f, 28.3f)
                reflectiveCurveToRelative(20.5f, 7.8f, 28.3f, 0f)
                lineToRelative(56.3f, -56.3f)
                lineToRelative(5.9f, 5.9f)
                curveToRelative(15.6f, 15.6f, 15.6f, 40.9f, 0f, 56.6f)
                lineToRelative(-88f, 88f)
                curveToRelative(-15.6f, 15.6f, -40.9f, 15.6f, -56.6f, 0f)
                lineToRelative(-69.1f, -69.1f)
                lineToRelative(144.6f, -144.6f)
                close()
            }
        }.build()
        return _PencilRuler!!
    }

@Suppress("ObjectPropertyName")
private var _PencilRuler: ImageVector? = null
