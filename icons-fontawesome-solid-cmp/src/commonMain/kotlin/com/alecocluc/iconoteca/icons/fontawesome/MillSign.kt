package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MillSign: ImageVector
    get() {
        if (_MillSign != null) {
            return _MillSign!!
        }
        _MillSign = ImageVector.Builder(
            name = "MillSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(297f, -22.2f)
                curveToRelative(12.3f, 5f, 18.2f, 19f, 13.2f, 31.3f)
                lineToRelative(-29f, 71.3f)
                curveTo(338.8f, 85.1f, 384f, 133.3f, 384f, 192f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -208f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                curveToRelative(-6.4f, 0f, -12.5f, 1.2f, -18f, 3.5f)
                lineToRelative(-30f, 73.8f)
                lineToRelative(0f, 178.7f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -21.2f)
                lineToRelative(-57.8f, 142.2f)
                curveToRelative(-5f, 12.3f, -19f, 18.2f, -31.3f, 13.2f)
                reflectiveCurveToRelative(-18.2f, -19f, -13.2f, -31.3f)
                lineTo(160f, 251.3f)
                lineTo(160f, 192f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                reflectiveCurveToRelative(-48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 417.7f, 0f, 400f)
                lineTo(0f, 112f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                curveToRelative(10.9f, 0f, 20.5f, 5.4f, 26.3f, 13.7f)
                curveToRelative(16f, -8.7f, 34.3f, -13.7f, 53.7f, -13.7f)
                curveToRelative(31.3f, 0f, 59.7f, 12.9f, 80f, 33.6f)
                curveToRelative(9.6f, -9.8f, 20.9f, -17.8f, 33.5f, -23.5f)
                lineTo(265.8f, -9f)
                curveToRelative(5f, -12.3f, 19f, -18.2f, 31.3f, -13.2f)
                close()
            }
        }.build()
        return _MillSign!!
    }

@Suppress("ObjectPropertyName")
private var _MillSign: ImageVector? = null
