package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandshakeAngle: ImageVector
    get() {
        if (_HandshakeAngle != null) {
            return _HandshakeAngle!!
        }
        _HandshakeAngle = ImageVector.Builder(
            name = "HandshakeAngle",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(268.9f, 53.2f)
                lineTo(152.3f, 182.8f)
                curveToRelative(-4.6f, 5.1f, -4.4f, 13f, 0.5f, 17.9f)
                curveToRelative(30.5f, 30.5f, 80f, 30.5f, 110.5f, 0f)
                lineToRelative(31.8f, -31.8f)
                curveToRelative(4.2f, -4.2f, 9.5f, -6.5f, 14.9f, -6.9f)
                curveToRelative(6.8f, -0.6f, 13.8f, 1.7f, 19f, 6.9f)
                lineTo(505.6f, 344f)
                lineTo(576f, 288f)
                lineTo(576f, 0f)
                lineTo(464f, 64f)
                lineTo(440.2f, 48.1f)
                curveTo(424.4f, 37.6f, 405.9f, 32f, 386.9f, 32f)
                lineToRelative(-70.4f, 0f)
                curveToRelative(-1.1f, 0f, -2.3f, 0f, -3.4f, 0.1f)
                curveToRelative(-16.9f, 0.9f, -32.8f, 8.5f, -44.2f, 21.1f)
                close()
                moveTo(116.6f, 150.7f)
                lineTo(223.4f, 32f)
                lineTo(183.8f, 32f)
                curveToRelative(-25.5f, 0f, -49.9f, 10.1f, -67.9f, 28.1f)
                lineTo(0f, 192f)
                lineTo(0f, 544f)
                lineTo(144f, 408f)
                lineTo(156.4f, 418.3f)
                curveToRelative(23f, 19.2f, 52f, 29.7f, 81.9f, 29.7f)
                lineToRelative(15.7f, 0f)
                lineToRelative(-7f, -7f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(41f, 41f)
                lineToRelative(9f, 0f)
                curveToRelative(19.1f, 0f, 37.8f, -4.3f, 54.8f, -12.3f)
                lineTo(359f, 409f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(32f, 32f)
                lineToRelative(17.5f, -17.5f)
                curveToRelative(8.9f, -8.9f, 11.5f, -21.8f, 7.6f, -33.1f)
                lineToRelative(-137.9f, -136.8f)
                lineToRelative(-14.9f, 14.9f)
                curveToRelative(-49.3f, 49.3f, -129.1f, 49.3f, -178.4f, 0f)
                curveToRelative(-23f, -23f, -23.9f, -59.9f, -2.2f, -84f)
                close()
            }
        }.build()
        return _HandshakeAngle!!
    }

@Suppress("ObjectPropertyName")
private var _HandshakeAngle: ImageVector? = null
