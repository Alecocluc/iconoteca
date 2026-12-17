package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.PenToSquare: ImageVector
    get() {
        if (_PenToSquare != null) {
            return _PenToSquare!!
        }
        _PenToSquare = ImageVector.Builder(
            name = "PenToSquare",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(441f, 58.9f)
                lineTo(453.1f, 71f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineTo(424f, 134.1f)
                lineTo(377.9f, 88f)
                lineTo(407f, 58.9f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                close()
                moveTo(209.8f, 256.2f)
                lineTo(344f, 121.9f)
                lineTo(390.1f, 168f)
                lineTo(255.8f, 302.2f)
                curveToRelative(-2.9f, 2.9f, -6.5f, 5f, -10.4f, 6.1f)
                lineToRelative(-58.5f, 16.7f)
                lineToRelative(16.7f, -58.5f)
                curveToRelative(1.1f, -3.9f, 3.2f, -7.5f, 6.1f, -10.4f)
                close()
                moveTo(373.1f, 25f)
                lineTo(175.8f, 222.2f)
                curveToRelative(-8.7f, 8.7f, -15f, 19.4f, -18.3f, 31.1f)
                lineToRelative(-28.6f, 100f)
                curveToRelative(-2.4f, 8.4f, -0.1f, 17.4f, 6.1f, 23.6f)
                reflectiveCurveToRelative(15.2f, 8.5f, 23.6f, 6.1f)
                lineToRelative(100f, -28.6f)
                curveToRelative(11.8f, -3.4f, 22.5f, -9.7f, 31.1f, -18.3f)
                lineTo(487f, 138.9f)
                curveToRelative(28.1f, -28.1f, 28.1f, -73.7f, 0f, -101.8f)
                lineTo(474.9f, 25f)
                curveTo(446.8f, -3.1f, 401.2f, -3.1f, 373.1f, 25f)
                close()
                moveTo(88f, 64f)
                curveTo(39.4f, 64f, 0f, 103.4f, 0f, 152f)
                lineTo(0f, 424f)
                curveToRelative(0f, 48.6f, 39.4f, 88f, 88f, 88f)
                lineToRelative(272f, 0f)
                curveToRelative(48.6f, 0f, 88f, -39.4f, 88f, -88f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 22.1f, -17.9f, 40f, -40f, 40f)
                lineTo(88f, 464f)
                curveToRelative(-22.1f, 0f, -40f, -17.9f, -40f, -40f)
                lineToRelative(0f, -272f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                lineToRelative(112f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(88f, 64f)
                close()
            }
        }.build()
        return _PenToSquare!!
    }

@Suppress("ObjectPropertyName")
private var _PenToSquare: ImageVector? = null
