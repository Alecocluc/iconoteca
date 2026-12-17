package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Ferry: ImageVector
    get() {
        if (_Ferry != null) {
            return _Ferry!!
        }
        _Ferry = ImageVector.Builder(
            name = "Ferry",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineTo(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(48f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 128f)
                lineToRelative(-0.1f, 0f)
                curveToRelative(0.1f, 0.7f, 0.1f, 1.3f, 0.1f, 2f)
                curveToRelative(0f, 30.2f, -7.6f, 59.8f, -22f, 86.3f)
                lineToRelative(-12.7f, 23.3f)
                lineToRelative(-0.6f, 1f)
                curveToRelative(-22.3f, -11.3f, -46.5f, -16.8f, -70.8f, -16.7f)
                curveToRelative(-32.5f, 0.2f, -64.9f, 10.7f, -92.4f, 31.4f)
                curveToRelative(-22.1f, 16.6f, -29.1f, 16.6f, -51.2f, 0f)
                curveToRelative(-28.1f, -21.1f, -61.3f, -31.6f, -94.4f, -31.4f)
                curveToRelative(-23.6f, 0.2f, -47.1f, 5.7f, -68.7f, 16.7f)
                lineToRelative(-0.6f, -1f)
                lineToRelative(-12.7f, -23.3f)
                curveToRelative(-14.4f, -26.5f, -22f, -56.2f, -22f, -86.3f)
                curveToRelative(0f, -0.7f, 0f, -1.4f, 0.1f, -2f)
                lineToRelative(-0.1f, 0f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -32f)
                close()
                moveTo(160f, 256f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-288f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 112f)
                close()
                moveTo(403.4f, 476.1f)
                curveTo(379.1f, 494.3f, 351.1f, 512f, 320f, 512f)
                reflectiveCurveToRelative(-59.1f, -17.7f, -83.4f, -35.9f)
                curveToRelative(-21.3f, -16.1f, -49.9f, -16.1f, -71.2f, 0f)
                curveToRelative(-23.8f, 17.9f, -54.1f, 35.5f, -88.1f, 35.3f)
                curveToRelative(-20.4f, -0.1f, -40.7f, -6.7f, -59.8f, -21.1f)
                curveToRelative(-10.6f, -8f, -12.7f, -23f, -4.7f, -33.6f)
                reflectiveCurveToRelative(23f, -12.7f, 33.6f, -4.7f)
                curveToRelative(11.3f, 8.5f, 21.6f, 11.4f, 31.2f, 11.5f)
                curveToRelative(17.6f, 0.1f, 37.3f, -9.4f, 58.9f, -25.7f)
                curveToRelative(38.4f, -29f, 90.5f, -29f, 129f, 0f)
                curveToRelative(24f, 18.1f, 40.7f, 26.3f, 54.5f, 26.3f)
                reflectiveCurveToRelative(30.5f, -8.2f, 54.5f, -26.3f)
                curveToRelative(38.4f, -29f, 90.5f, -29f, 129f, 0f)
                curveToRelative(16.9f, 12.7f, 32.9f, 21.5f, 47.8f, 24.6f)
                curveToRelative(13.7f, 2.8f, 27.4f, 0.9f, 42.3f, -10.3f)
                curveToRelative(10.6f, -8f, 25.6f, -5.9f, 33.6f, 4.7f)
                reflectiveCurveToRelative(5.9f, 25.6f, -4.7f, 33.6f)
                curveToRelative(-26.4f, 19.9f, -54.2f, 24.4f, -80.7f, 19.1f)
                curveToRelative(-25.3f, -5.1f, -48.1f, -18.9f, -67.2f, -33.3f)
                curveToRelative(-21.3f, -16.1f, -49.9f, -16.1f, -71.2f, 0f)
                close()
            }
        }.build()
        return _Ferry!!
    }

@Suppress("ObjectPropertyName")
private var _Ferry: ImageVector? = null
