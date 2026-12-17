package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Route: ImageVector
    get() {
        if (_Route != null) {
            return _Route!!
        }
        _Route = ImageVector.Builder(
            name = "Route",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 96f)
                curveToRelative(0f, 50.2f, -59.1f, 125.1f, -84.6f, 155f)
                curveToRelative(-3.8f, 4.4f, -9.4f, 6.1f, -14.5f, 5f)
                lineTo(320f, 256f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                reflectiveCurveToRelative(-43f, 96f, -96f, 96f)
                lineToRelative(-276.4f, 0f)
                curveToRelative(8.7f, -9.9f, 19.3f, -22.6f, 30f, -36.8f)
                curveToRelative(6.3f, -8.4f, 12.8f, -17.6f, 19f, -27.2f)
                lineTo(416f, 448f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-96f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                reflectiveCurveToRelative(43f, -96f, 96f, -96f)
                lineToRelative(39.8f, 0f)
                curveToRelative(-21f, -31.5f, -39.8f, -67.7f, -39.8f, -96f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                close()
                moveTo(117.1f, 489.1f)
                curveToRelative(-3.8f, 4.3f, -7.2f, 8.1f, -10.1f, 11.3f)
                lineToRelative(-1.8f, 2f)
                lineToRelative(-0.2f, -0.2f)
                curveToRelative(-6f, 4.6f, -14.6f, 4f, -20f, -1.8f)
                curveToRelative(-25.2f, -27.4f, -85f, -97.9f, -85f, -148.4f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                curveToRelative(0f, 30f, -21.1f, 67f, -43.5f, 97.9f)
                curveToRelative(-10.7f, 14.7f, -21.7f, 28f, -30.8f, 38.5f)
                lineToRelative(-0.6f, 0.7f)
                close()
                moveTo(128f, 352f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveTo(416f, 128f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _Route!!
    }

@Suppress("ObjectPropertyName")
private var _Route: ImageVector? = null
