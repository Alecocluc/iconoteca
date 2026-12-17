package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Utensils: ImageVector
    get() {
        if (_Utensils != null) {
            return _Utensils!!
        }
        _Utensils = ImageVector.Builder(
            name = "Utensils",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(63.9f, 14.4f)
                curveTo(63.1f, 6.2f, 56.2f, 0f, 48f, 0f)
                reflectiveCurveToRelative(-15.1f, 6.2f, -16f, 14.3f)
                lineTo(17.9f, 149.7f)
                curveToRelative(-1.3f, 6f, -1.9f, 12.1f, -1.9f, 18.2f)
                curveToRelative(0f, 45.9f, 35.1f, 83.6f, 80f, 87.7f)
                lineTo(96f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -224.4f)
                curveToRelative(44.9f, -4.1f, 80f, -41.8f, 80f, -87.7f)
                curveToRelative(0f, -6.1f, -0.6f, -12.2f, -1.9f, -18.2f)
                lineTo(223.9f, 14.3f)
                curveTo(223.1f, 6.2f, 216.2f, 0f, 208f, 0f)
                reflectiveCurveToRelative(-15.1f, 6.2f, -15.9f, 14.4f)
                lineTo(178.5f, 149.9f)
                curveToRelative(-0.6f, 5.7f, -5.4f, 10.1f, -11.1f, 10.1f)
                curveToRelative(-5.8f, 0f, -10.6f, -4.4f, -11.2f, -10.2f)
                lineTo(143.9f, 14.6f)
                curveTo(143.2f, 6.3f, 136.3f, 0f, 128f, 0f)
                reflectiveCurveToRelative(-15.2f, 6.3f, -15.9f, 14.6f)
                lineTo(99.8f, 149.8f)
                curveToRelative(-0.5f, 5.8f, -5.4f, 10.2f, -11.2f, 10.2f)
                curveToRelative(-5.8f, 0f, -10.6f, -4.4f, -11.1f, -10.1f)
                lineTo(63.9f, 14.4f)
                close()
                moveTo(448f, 0f)
                curveTo(432f, 0f, 320f, 32f, 320f, 176f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -448f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
            }
        }.build()
        return _Utensils!!
    }

@Suppress("ObjectPropertyName")
private var _Utensils: ImageVector? = null
