package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.HandPointLeft: ImageVector
    get() {
        if (_HandPointLeft != null) {
            return _HandPointLeft!!
        }
        _HandPointLeft = ImageVector.Builder(
            name = "HandPointLeft",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 128f)
                lineToRelative(177.6f, 0f)
                curveToRelative(-1f, 5.2f, -1.6f, 10.5f, -1.6f, 16f)
                lineToRelative(0f, 16f)
                lineToRelative(-176f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                close()
                moveToRelative(224f, 16f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(24f, 0f)
                curveToRelative(66.3f, 0f, 120f, 53.7f, 120f, 120f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 52.5f, -33.7f, 97.1f, -80.7f, 113.4f)
                curveToRelative(0.5f, -3.1f, 0.7f, -6.2f, 0.7f, -9.4f)
                curveToRelative(0f, -20f, -9.2f, -37.9f, -23.6f, -49.7f)
                curveToRelative(4.9f, -9f, 7.6f, -19.4f, 7.6f, -30.3f)
                curveToRelative(0f, -15.1f, -5.3f, -29f, -14f, -40f)
                curveToRelative(8.8f, -11f, 14f, -24.9f, 14f, -40f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -80f)
                close()
                moveToRelative(32f, -80f)
                lineToRelative(0f, 0f)
                curveToRelative(-18f, 0f, -34.6f, 6f, -48f, 16f)
                lineTo(64f, 80f)
                curveTo(28.7f, 80f, 0f, 108.7f, 0f, 144f)
                reflectiveCurveToRelative(28.7f, 64f, 64f, 64f)
                lineToRelative(82f, 0f)
                curveToRelative(-1.3f, 5.1f, -2f, 10.5f, -2f, 16f)
                curveToRelative(0f, 25.3f, 14.7f, 47.2f, 36f, 57.6f)
                curveToRelative(-2.6f, 7f, -4f, 14.5f, -4f, 22.4f)
                curveToRelative(0f, 20f, 9.2f, 37.9f, 23.6f, 49.7f)
                curveToRelative(-4.9f, 9f, -7.6f, 19.4f, -7.6f, 30.3f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(88f, 0f)
                curveToRelative(92.8f, 0f, 168f, -75.2f, 168f, -168f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -92.8f, -75.2f, -168f, -168f, -168f)
                lineToRelative(-24f, 0f)
                close()
                moveTo(256f, 400f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                lineToRelative(64f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(240f, 224f)
                curveToRelative(0f, 5.5f, 0.7f, 10.9f, 2f, 16f)
                lineToRelative(-34f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 16f)
                close()
                moveToRelative(24f, 64f)
                lineToRelative(40f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineToRelative(-64f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                lineToRelative(24f, 0f)
                close()
            }
        }.build()
        return _HandPointLeft!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointLeft: ImageVector? = null
