package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShippingFast: ImageVector
    get() {
        if (_ShippingFast != null) {
            return _ShippingFast!!
        }
        _ShippingFast = ImageVector.Builder(
            name = "ShippingFast",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(288f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 32f)
                lineToRelative(50.7f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(621.3f, 192f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(640f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-3.3f, 0f)
                curveToRelative(-10.4f, 36.9f, -44.4f, 64f, -84.7f, 64f)
                reflectiveCurveToRelative(-74.2f, -27.1f, -84.7f, -64f)
                lineToRelative(-102.6f, 0f)
                curveToRelative(-10.4f, 36.9f, -44.4f, 64f, -84.7f, 64f)
                reflectiveCurveToRelative(-74.2f, -27.1f, -84.7f, -64f)
                lineToRelative(-3.3f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -48f)
                lineToRelative(-40f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(112f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(24f, 240f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(176f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(24f, 144f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveTo(10.7f, 96f, 24f, 96f)
                lineToRelative(40f, 0f)
                close()
                moveTo(576f, 288f)
                lineToRelative(0f, -50.7f)
                lineToRelative(-45.3f, -45.3f)
                lineToRelative(-50.7f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(96f, 0f)
                close()
                moveTo(256f, 424f)
                arcToRelative(40f, 40f, 0f, true, false, -80f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, 80f, 0f)
                close()
                moveToRelative(232f, 40f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
            }
        }.build()
        return _ShippingFast!!
    }

@Suppress("ObjectPropertyName")
private var _ShippingFast: ImageVector? = null
