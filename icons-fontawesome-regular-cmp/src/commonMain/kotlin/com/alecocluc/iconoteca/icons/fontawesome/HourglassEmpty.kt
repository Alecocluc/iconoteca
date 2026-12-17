package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.HourglassEmpty: ImageVector
    get() {
        if (_HourglassEmpty != null) {
            return _HourglassEmpty!!
        }
        _HourglassEmpty = ImageVector.Builder(
            name = "HourglassEmpty",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 0f)
                curveTo(10.7f, 0f, 0f, 10.7f, 0f, 24f)
                reflectiveCurveTo(10.7f, 48f, 24f, 48f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, 19f)
                curveToRelative(0f, 40.3f, 16f, 79f, 44.5f, 107.5f)
                lineToRelative(81.5f, 81.5f)
                lineToRelative(-81.5f, 81.5f)
                curveTo(48f, 366f, 32f, 404.7f, 32f, 445f)
                lineToRelative(0f, 19f)
                lineToRelative(-8f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(336f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -40.3f, -16f, -79f, -44.5f, -107.5f)
                lineToRelative(-81.5f, -81.5f)
                lineToRelative(81.5f, -81.5f)
                curveTo(336f, 146f, 352f, 107.3f, 352f, 67f)
                lineToRelative(0f, -19f)
                lineToRelative(8f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveTo(373.3f, 0f, 360f, 0f)
                lineTo(24f, 0f)
                close()
                moveTo(192f, 289.9f)
                lineToRelative(81.5f, 81.5f)
                curveTo(293f, 391f, 304f, 417.4f, 304f, 445f)
                lineToRelative(0f, 19f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -27.6f, 11f, -54f, 30.5f, -73.5f)
                lineTo(192f, 289.9f)
                close()
                moveToRelative(0f, -67.9f)
                lineToRelative(-81.5f, -81.5f)
                curveTo(91f, 121f, 80f, 94.6f, 80f, 67f)
                lineToRelative(0f, -19f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, 19f)
                curveToRelative(0f, 27.6f, -11f, 54f, -30.5f, 73.5f)
                lineTo(192f, 222.1f)
                close()
            }
        }.build()
        return _HourglassEmpty!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassEmpty: ImageVector? = null
