package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GraduationCap: ImageVector
    get() {
        if (_GraduationCap != null) {
            return _GraduationCap!!
        }
        _GraduationCap = ImageVector.Builder(
            name = "GraduationCap",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 195.8f)
                lineToRelative(209.2f, 86.1f)
                curveToRelative(9.8f, 4f, 20.2f, 6.1f, 30.8f, 6.1f)
                reflectiveCurveToRelative(21f, -2.1f, 30.8f, -6.1f)
                lineToRelative(242.4f, -99.8f)
                curveToRelative(9f, -3.7f, 14.8f, -12.4f, 14.8f, -22.1f)
                reflectiveCurveToRelative(-5.8f, -18.4f, -14.8f, -22.1f)
                lineTo(318.8f, 38.1f)
                curveTo(309f, 34.1f, 298.6f, 32f, 288f, 32f)
                reflectiveCurveToRelative(-21f, 2.1f, -30.8f, 6.1f)
                lineTo(14.8f, 137.9f)
                curveTo(5.8f, 141.6f, 0f, 150.3f, 0f, 160f)
                lineTo(0f, 456f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -260.2f)
                close()
                moveToRelative(48f, 71.7f)
                lineTo(96f, 384f)
                curveToRelative(0f, 53f, 86f, 96f, 192f, 96f)
                reflectiveCurveToRelative(192f, -43f, 192f, -96f)
                lineToRelative(0f, -116.6f)
                lineToRelative(-142.9f, 58.9f)
                curveToRelative(-15.6f, 6.4f, -32.2f, 9.7f, -49.1f, 9.7f)
                reflectiveCurveToRelative(-33.5f, -3.3f, -49.1f, -9.7f)
                lineTo(96f, 267.4f)
                close()
            }
        }.build()
        return _GraduationCap!!
    }

@Suppress("ObjectPropertyName")
private var _GraduationCap: ImageVector? = null
