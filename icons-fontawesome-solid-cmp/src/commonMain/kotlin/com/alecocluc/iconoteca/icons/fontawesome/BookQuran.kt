package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookQuran: ImageVector
    get() {
        if (_BookQuran != null) {
            return _BookQuran!!
        }
        _BookQuran = ImageVector.Builder(
            name = "BookQuran",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 512f)
                lineToRelative(288f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                lineTo(48f, 0f)
                curveTo(21.5f, 0f, 0f, 21.5f, 0f, 48f)
                lineTo(0f, 336f)
                curveToRelative(0f, 20.9f, 13.4f, 38.7f, 32f, 45.3f)
                lineTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                close()
                moveTo(352f, 384f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-256f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(256f, 0f)
                close()
                moveTo(273.1f, 144.4f)
                curveToRelative(2.5f, -6.1f, 11.2f, -6.1f, 13.7f, 0f)
                lineToRelative(10.3f, 24.8f)
                lineToRelative(26.8f, 2.1f)
                curveToRelative(6.6f, 0.5f, 9.2f, 8.7f, 4.2f, 13f)
                lineTo(307.8f, 201.9f)
                lineTo(314f, 228f)
                curveToRelative(1.5f, 6.4f, -5.5f, 11.5f, -11.1f, 8.1f)
                lineToRelative(-22.9f, -14f)
                lineToRelative(-22.9f, 14f)
                curveToRelative(-5.6f, 3.4f, -12.6f, -1.6f, -11.1f, -8.1f)
                lineToRelative(6.2f, -26.1f)
                lineToRelative(-20.4f, -17.5f)
                curveToRelative(-5f, -4.3f, -2.3f, -12.5f, 4.2f, -13f)
                lineToRelative(26.8f, -2.1f)
                lineToRelative(10.3f, -24.8f)
                close()
                moveTo(100f, 192f)
                curveToRelative(0f, -68.5f, 55.5f, -124f, 124f, -124f)
                curveToRelative(23.8f, 0f, 46.1f, 6.7f, 65f, 18.4f)
                curveToRelative(4.8f, 2.9f, 6.9f, 8.8f, 5f, 14.1f)
                reflectiveCurveToRelative(-7.1f, 8.6f, -12.7f, 8f)
                curveToRelative(-3.1f, -0.3f, -6.2f, -0.5f, -9.4f, -0.5f)
                curveToRelative(-46.4f, 0f, -84f, 37.6f, -84f, 84f)
                reflectiveCurveToRelative(37.6f, 84f, 84f, 84f)
                curveToRelative(3.2f, 0f, 6.3f, -0.2f, 9.4f, -0.5f)
                curveToRelative(5.6f, -0.6f, 10.8f, 2.7f, 12.7f, 8f)
                reflectiveCurveToRelative(-0.3f, 11.2f, -5f, 14.1f)
                curveToRelative(-18.9f, 11.7f, -41.2f, 18.4f, -65f, 18.4f)
                curveToRelative(-68.5f, 0f, -124f, -55.5f, -124f, -124f)
                close()
            }
        }.build()
        return _BookQuran!!
    }

@Suppress("ObjectPropertyName")
private var _BookQuran: ImageVector? = null
