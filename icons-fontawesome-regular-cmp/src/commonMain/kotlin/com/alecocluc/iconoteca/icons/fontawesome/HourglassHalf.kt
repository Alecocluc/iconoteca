package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.HourglassHalf: ImageVector
    get() {
        if (_HourglassHalf != null) {
            return _HourglassHalf!!
        }
        _HourglassHalf = ImageVector.Builder(
            name = "HourglassHalf",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 24f)
                curveTo(0f, 10.7f, 10.7f, 0f, 24f, 0f)
                lineTo(360f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, 19f)
                curveToRelative(0f, 40.3f, -16f, 79f, -44.5f, 107.5f)
                lineToRelative(-81.5f, 81.5f)
                lineToRelative(81.5f, 81.5f)
                curveTo(336f, 366f, 352f, 404.7f, 352f, 445f)
                lineToRelative(0f, 19f)
                lineToRelative(8f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(24f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -40.3f, 16f, -79f, 44.5f, -107.5f)
                lineToRelative(81.5f, -81.5f)
                lineToRelative(-81.5f, -81.5f)
                curveTo(48f, 146f, 32f, 107.3f, 32f, 67f)
                lineToRelative(0f, -19f)
                lineToRelative(-8f, 0f)
                curveTo(10.7f, 48f, 0f, 37.3f, 0f, 24f)
                close()
                moveTo(110.5f, 371.5f)
                curveToRelative(-3.9f, 3.9f, -7.5f, 8.1f, -10.7f, 12.5f)
                lineToRelative(184.4f, 0f)
                curveToRelative(-3.2f, -4.4f, -6.8f, -8.6f, -10.7f, -12.5f)
                lineToRelative(-81.5f, -81.5f)
                lineToRelative(-81.5f, 81.5f)
                close()
                moveTo(80.8f, 432f)
                curveToRelative(-0.5f, 4.3f, -0.8f, 8.6f, -0.8f, 13f)
                lineToRelative(0f, 19f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -4.4f, -0.3f, -8.7f, -0.8f, -13f)
                lineTo(80.8f, 432f)
                close()
                moveTo(254.1f, 160f)
                lineToRelative(-124.1f, 0f)
                lineToRelative(62.1f, 62.1f)
                lineToRelative(62.1f, -62.1f)
                close()
                moveToRelative(39.7f, -48f)
                curveTo(300.4f, 98.1f, 304f, 82.7f, 304f, 67f)
                lineToRelative(0f, -19f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, 19f)
                curveToRelative(0f, 15.7f, 3.6f, 31.1f, 10.2f, 45f)
                lineToRelative(203.5f, 0f)
                close()
            }
        }.build()
        return _HourglassHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassHalf: ImageVector? = null
