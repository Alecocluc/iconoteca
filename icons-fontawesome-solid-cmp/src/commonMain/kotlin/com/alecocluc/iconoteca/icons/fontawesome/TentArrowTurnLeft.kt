package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TentArrowTurnLeft: ImageVector
    get() {
        if (_TentArrowTurnLeft != null) {
            return _TentArrowTurnLeft!!
        }
        _TentArrowTurnLeft = ImageVector.Builder(
            name = "TentArrowTurnLeft",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(-0.5f, 113f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-31f, -31f)
                lineToRelative(350.1f, 0f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -48.6f, -39.4f, -88f, -88f, -88f)
                lineToRelative(-350.1f, 0f)
                lineToRelative(31f, -31f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveTo(80.9f, -2.3f, 71.5f, 7f)
                lineTo(-0.5f, 79f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                close()
                moveTo(60.3f, 292.6f)
                lineTo(37.1f, 476f)
                curveToRelative(-2.4f, 19.1f, 12.5f, 36f, 31.7f, 36f)
                lineToRelative(154.5f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -117.4f)
                curveToRelative(0f, -5.9f, 4.7f, -10.6f, 10.6f, -10.6f)
                curveToRelative(4f, 0f, 7.7f, 2.3f, 9.5f, 5.9f)
                lineToRelative(68.2f, 136.5f)
                curveToRelative(5.4f, 10.8f, 16.5f, 17.7f, 28.6f, 17.7f)
                lineToRelative(71.9f, 0f)
                curveToRelative(19.3f, 0f, 34.2f, -16.9f, 31.7f, -36f)
                lineTo(452.7f, 292.7f)
                curveToRelative(-1.2f, -9.7f, -6.9f, -18.4f, -15.3f, -23.4f)
                lineTo(271.9f, 169.9f)
                curveToRelative(-10.2f, -6.1f, -22.9f, -6.1f, -33.1f, 0.1f)
                lineTo(75.4f, 269.3f)
                curveToRelative(-8.3f, 5.1f, -13.9f, 13.7f, -15.1f, 23.3f)
                close()
            }
        }.build()
        return _TentArrowTurnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TentArrowTurnLeft: ImageVector? = null
