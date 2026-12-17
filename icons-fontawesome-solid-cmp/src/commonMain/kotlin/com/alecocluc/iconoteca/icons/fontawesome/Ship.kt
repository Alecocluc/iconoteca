package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Ship: ImageVector
    get() {
        if (_Ship != null) {
            return _Ship!!
        }
        _Ship = ImageVector.Builder(
            name = "Ship",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(272f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 16f)
                lineToRelative(-16f, 0f)
                curveToRelative(-44.2f, 0f, -80f, 35.8f, -80f, 80f)
                lineToRelative(0f, 108.8f)
                lineToRelative(-21.6f, 8.6f)
                curveToRelative(-14.8f, 5.9f, -22.5f, 22.4f, -17.4f, 37.5f)
                curveToRelative(10.4f, 31.3f, 26.8f, 59.3f, 47.7f, 83.1f)
                curveToRelative(20.1f, -9.2f, 41.7f, -13.9f, 63.3f, -14f)
                curveToRelative(33.1f, -0.2f, 66.3f, 10.2f, 94.4f, 31.4f)
                lineToRelative(1.6f, 1.2f)
                lineToRelative(0f, -215f)
                lineToRelative(-104f, 41.6f)
                lineToRelative(0f, -83.2f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(224f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 83.2f)
                lineToRelative(-104f, -41.6f)
                lineToRelative(0f, 215f)
                lineToRelative(1.6f, -1.2f)
                curveToRelative(27.5f, -20.7f, 59.9f, -31.2f, 92.4f, -31.4f)
                curveToRelative(22.3f, -0.1f, 44.6f, 4.5f, 65.3f, 14f)
                curveToRelative(20.9f, -23.7f, 37.3f, -51.8f, 47.7f, -83.1f)
                curveToRelative(5f, -15.2f, -2.6f, -31.6f, -17.4f, -37.5f)
                lineTo(512f, 252.8f)
                lineTo(512f, 144f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(272f, 0f)
                close()
                moveTo(403.4f, 476.1f)
                curveToRelative(21.3f, -16.1f, 49.9f, -16.1f, 71.2f, 0f)
                curveToRelative(19f, 14.4f, 41.9f, 28.2f, 67.2f, 33.3f)
                curveToRelative(26.5f, 5.4f, 54.3f, 0.8f, 80.7f, -19.1f)
                curveToRelative(10.6f, -8f, 12.7f, -23f, 4.7f, -33.6f)
                reflectiveCurveToRelative(-23f, -12.7f, -33.6f, -4.7f)
                curveToRelative(-14.9f, 11.2f, -28.6f, 13.1f, -42.3f, 10.3f)
                curveToRelative(-14.9f, -3f, -30.9f, -11.9f, -47.8f, -24.6f)
                curveToRelative(-38.4f, -29f, -90.5f, -29f, -129f, 0f)
                curveToRelative(-24f, 18.1f, -40.7f, 26.3f, -54.5f, 26.3f)
                reflectiveCurveToRelative(-30.5f, -8.2f, -54.5f, -26.3f)
                curveToRelative(-38.4f, -29f, -90.5f, -29f, -129f, 0f)
                curveToRelative(-21.6f, 16.3f, -41.3f, 25.8f, -58.9f, 25.7f)
                curveToRelative(-9.6f, -0.1f, -19.9f, -3f, -31.2f, -11.5f)
                curveToRelative(-10.6f, -8f, -25.6f, -5.9f, -33.6f, 4.7f)
                reflectiveCurveTo(7f, 482.3f, 17.6f, 490.3f)
                curveToRelative(19.1f, 14.4f, 39.4f, 21f, 59.8f, 21.1f)
                curveToRelative(33.9f, 0.2f, 64.3f, -17.4f, 88.1f, -35.3f)
                curveToRelative(21.3f, -16.1f, 49.9f, -16.1f, 71.2f, 0f)
                curveToRelative(24.2f, 18.3f, 52.3f, 35.9f, 83.4f, 35.9f)
                reflectiveCurveToRelative(59.1f, -17.7f, 83.4f, -35.9f)
                close()
            }
        }.build()
        return _Ship!!
    }

@Suppress("ObjectPropertyName")
private var _Ship: ImageVector? = null
