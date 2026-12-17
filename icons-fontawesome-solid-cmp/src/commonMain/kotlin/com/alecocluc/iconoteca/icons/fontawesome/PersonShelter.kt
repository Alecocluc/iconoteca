package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonShelter: ImageVector
    get() {
        if (_PersonShelter != null) {
            return _PersonShelter!!
        }
        _PersonShelter = ImageVector.Builder(
            name = "PersonShelter",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(271.9f, 4.2f)
                curveToRelative(-9.8f, -5.6f, -21.9f, -5.6f, -31.8f, 0f)
                lineToRelative(-224f, 128f)
                curveTo(6.2f, 137.9f, 0f, 148.5f, 0f, 160f)
                lineTo(0f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineTo(64f, 178.6f)
                lineTo(256f, 68.9f)
                lineTo(448f, 178.6f)
                lineTo(448f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -11.5f, -6.2f, -22.1f, -16.1f, -27.8f)
                lineToRelative(-224f, -128f)
                close()
                moveTo(256f, 208f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
                moveToRelative(-8f, 192f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -174.5f)
                lineToRelative(26.9f, 49.9f)
                curveToRelative(6.3f, 11.7f, 20.8f, 16f, 32.5f, 9.8f)
                reflectiveCurveToRelative(16f, -20.8f, 9.8f, -32.5f)
                lineToRelative(-33.2f, -61.7f)
                curveTo(329.7f, 245.1f, 294.4f, 224f, 256f, 224f)
                reflectiveCurveToRelative(-73.7f, 21.1f, -91.9f, 54.9f)
                lineToRelative(-33.2f, 61.7f)
                curveToRelative(-6.3f, 11.7f, -1.9f, 26.2f, 9.8f, 32.5f)
                reflectiveCurveToRelative(26.2f, 1.9f, 32.5f, -9.8f)
                lineTo(200f, 313.5f)
                lineTo(200f, 488f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -88f)
                close()
            }
        }.build()
        return _PersonShelter!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShelter: ImageVector? = null
