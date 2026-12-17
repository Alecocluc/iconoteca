package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandshakeSimpleSlash: ImageVector
    get() {
        if (_HandshakeSimpleSlash != null) {
            return _HandshakeSimpleSlash!!
        }
        _HandshakeSimpleSlash = ImageVector.Builder(
            name = "HandshakeSimpleSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-288f, -288f)
                lineToRelative(14.2f, -14.2f)
                curveToRelative(4.2f, -4.2f, 9.5f, -6.5f, 14.9f, -6.9f)
                curveToRelative(6.8f, -0.6f, 13.8f, 1.7f, 19f, 6.9f)
                lineTo(505.6f, 376f)
                lineTo(576f, 320f)
                lineTo(576f, 32f)
                lineTo(464f, 96f)
                lineTo(440.2f, 80.1f)
                curveTo(424.4f, 69.6f, 405.9f, 64f, 386.9f, 64f)
                lineToRelative(-70.4f, 0f)
                curveToRelative(-1.1f, 0f, -2.3f, 0f, -3.4f, 0.1f)
                curveToRelative(-16.9f, 0.9f, -32.8f, 8.5f, -44.2f, 21.1f)
                lineToRelative(-55.8f, 62.1f)
                lineToRelative(-34f, -34f)
                lineToRelative(44.3f, -49.2f)
                lineToRelative(-39.7f, 0f)
                curveToRelative(-15.3f, 0f, -30.1f, 3.6f, -43.5f, 10.4f)
                lineTo(41f, -24.9f)
                close()
                moveTo(0f, 69.8f)
                lineTo(0f, 320f)
                lineTo(156.4f, 450.3f)
                curveToRelative(23f, 19.2f, 52f, 29.7f, 81.9f, 29.7f)
                lineToRelative(15.7f, 0f)
                lineToRelative(-7f, -7f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(41f, 41f)
                lineToRelative(9f, 0f)
                curveToRelative(22.2f, 0f, 43.8f, -5.8f, 62.8f, -16.4f)
                lineTo(0f, 69.8f)
                close()
            }
        }.build()
        return _HandshakeSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _HandshakeSimpleSlash: ImageVector? = null
