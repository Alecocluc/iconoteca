package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandsBound: ImageVector
    get() {
        if (_HandsBound != null) {
            return _HandsBound!!
        }
        _HandsBound = ImageVector.Builder(
            name = "HandsBound",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(64f, 14.3f, 49.7f, 0f, 32f, 0f)
                reflectiveCurveTo(0f, 14.3f, 0f, 32f)
                lineTo(0f, 213.9f)
                curveToRelative(0f, 14.2f, 5.1f, 27.9f, 14.3f, 38.7f)
                lineTo(99.6f, 352f)
                lineTo(96f, 352f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(384f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-3.6f, 0f)
                lineToRelative(85.3f, -99.5f)
                curveToRelative(9.2f, -10.8f, 14.3f, -24.5f, 14.3f, -38.7f)
                lineTo(576f, 32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 112.8f)
                lineToRelative(-69.3f, 92.4f)
                curveToRelative(-5.7f, 7.6f, -16.1f, 9.6f, -24.2f, 4.8f)
                curveToRelative(-9.7f, -5.7f, -12.1f, -18.7f, -5.1f, -27.5f)
                lineTo(441f, 180f)
                curveToRelative(10.8f, -13.5f, 8.9f, -33.3f, -4.4f, -44.5f)
                reflectiveCurveToRelative(-33f, -9.8f, -44.5f, 3.2f)
                lineToRelative(-46.7f, 52.5f)
                curveTo(329f, 209.7f, 320f, 233.4f, 320f, 258.1f)
                lineToRelative(0f, 93.9f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -93.9f)
                curveToRelative(0f, -24.6f, -9f, -48.4f, -25.4f, -66.8f)
                lineToRelative(-46.7f, -52.5f)
                curveToRelative(-11.5f, -13f, -31.3f, -14.4f, -44.5f, -3.2f)
                reflectiveCurveTo(124.2f, 166.4f, 135f, 180f)
                lineToRelative(27.6f, 34.5f)
                curveToRelative(7f, 8.8f, 4.7f, 21.8f, -5.1f, 27.5f)
                curveToRelative(-8.1f, 4.8f, -18.6f, 2.7f, -24.2f, -4.8f)
                lineTo(64f, 144.8f)
                lineTo(64f, 32f)
                close()
                moveToRelative(64f, 448f)
                lineToRelative(0f, 32f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(96f, 432f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(32f, 0f)
                close()
            }
        }.build()
        return _HandsBound!!
    }

@Suppress("ObjectPropertyName")
private var _HandsBound: ImageVector? = null
