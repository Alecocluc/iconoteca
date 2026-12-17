package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlaneDeparture: ImageVector
    get() {
        if (_PlaneDeparture != null) {
            return _PlaneDeparture!!
        }
        _PlaneDeparture = ImageVector.Builder(
            name = "PlaneDeparture",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(372f, 143.9f)
                lineTo(172.7f, 40.2f)
                curveToRelative(-8f, -4.1f, -17.3f, -4.8f, -25.7f, -1.7f)
                lineToRelative(-41.1f, 15f)
                curveToRelative(-10.3f, 3.7f, -13.8f, 16.4f, -7.1f, 25f)
                lineTo(200.3f, 206.4f)
                lineTo(100.1f, 242.8f)
                lineTo(40f, 206.2f)
                curveToRelative(-6.2f, -3.8f, -13.8f, -4.5f, -20.7f, -2.1f)
                lineTo(3f, 210.1f)
                curveToRelative(-9.4f, 3.4f, -13.4f, 14.5f, -8.3f, 23.1f)
                lineToRelative(53.6f, 91.8f)
                curveToRelative(15.6f, 26.7f, 48.1f, 38.4f, 77.1f, 27.8f)
                lineToRelative(12.9f, -4.7f)
                lineToRelative(0f, 0f)
                lineToRelative(398.4f, -145f)
                curveToRelative(29.1f, -10.6f, 44f, -42.7f, 33.5f, -71.8f)
                reflectiveCurveToRelative(-42.7f, -44f, -71.8f, -33.5f)
                lineTo(372f, 143.9f)
                close()
                moveTo(32.2f, 448f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(512f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-512f, 0f)
                close()
            }
        }.build()
        return _PlaneDeparture!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneDeparture: ImageVector? = null
