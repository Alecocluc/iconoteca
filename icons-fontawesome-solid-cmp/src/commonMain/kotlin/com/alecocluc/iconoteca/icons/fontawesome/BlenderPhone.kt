package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BlenderPhone: ImageVector
    get() {
        if (_BlenderPhone != null) {
            return _BlenderPhone!!
        }
        _BlenderPhone = ImageVector.Builder(
            name = "BlenderPhone",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(151.4f, 13.2f)
                curveToRelative(10.2f, 5.8f, 14.5f, 18.4f, 10f, 29.3f)
                lineTo(138.2f, 98.8f)
                curveToRelative(-3.9f, 9.6f, -13.7f, 15.4f, -24f, 14.4f)
                lineToRelative(-20.2f, -2f)
                curveTo(78.7f, 152.9f, 78f, 198.9f, 91.9f, 241.1f)
                lineToRelative(22.4f, -2.2f)
                curveToRelative(10.3f, -1f, 20f, 4.8f, 24f, 14.4f)
                lineToRelative(23.2f, 56.3f)
                curveToRelative(4.5f, 10.9f, 0.2f, 23.4f, -10f, 29.3f)
                lineToRelative(-2.9f, 1.6f)
                curveToRelative(-33.6f, 19.2f, -81.7f, 16.2f, -106.2f, -21.6f)
                curveToRelative(-56.3f, -86.6f, -56.3f, -199.1f, 0f, -285.7f)
                curveToRelative(24.6f, -37.7f, 72.7f, -40.7f, 106.2f, -21.6f)
                lineToRelative(2.9f, 1.6f)
                close()
                moveTo(224f, 336f)
                lineTo(193.7f, 17.5f)
                curveTo(192.8f, 8.1f, 200.2f, 0f, 209.6f, 0f)
                lineToRelative(324f, 0f)
                curveToRelative(21.3f, 0f, 36.6f, 20.3f, 30.8f, 40.8f)
                lineTo(553.1f, 80f)
                lineTo(440f, 80f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(99.4f, 0f)
                lineToRelative(-18.3f, 64f)
                lineToRelative(-81.1f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(67.4f, 0f)
                lineToRelative(-27.4f, 96f)
                lineToRelative(-256f, 0f)
                close()
                moveToRelative(8f, 48f)
                lineToRelative(240f, 0f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 22.1f, -17.9f, 40f, -40f, 40f)
                lineToRelative(-240f, 0f)
                curveToRelative(-22.1f, 0f, -40f, -17.9f, -40f, -40f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                close()
                moveToRelative(120f, 88f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _BlenderPhone!!
    }

@Suppress("ObjectPropertyName")
private var _BlenderPhone: ImageVector? = null
