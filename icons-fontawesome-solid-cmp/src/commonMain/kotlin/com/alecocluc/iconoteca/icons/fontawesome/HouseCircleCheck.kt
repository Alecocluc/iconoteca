package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseCircleCheck: ImageVector
    get() {
        if (_HouseCircleCheck != null) {
            return _HouseCircleCheck!!
        }
        _HouseCircleCheck = ImageVector.Builder(
            name = "HouseCircleCheck",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(496f, 544f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, -288f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, 288f)
                close()
                moveTo(268.6f, 6.5f)
                curveToRelative(12.2f, -9.3f, 29.7f, -8.7f, 41.2f, 2f)
                lineToRelative(217.6f, 202f)
                curveToRelative(-10.2f, -1.7f, -20.7f, -2.6f, -31.3f, -2.6f)
                curveToRelative(-78.6f, 0f, -146.1f, 47.2f, -175.8f, 114.8f)
                curveToRelative(-5.1f, -1.8f, -10.5f, -2.8f, -16.2f, -2.8f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 96f)
                lineToRelative(91f, 0f)
                curveToRelative(6.1f, 17.3f, 14.6f, 33.4f, 25.1f, 48f)
                lineTo(144f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -176f)
                lineToRelative(-16f, 0f)
                curveToRelative(-13.2f, 0f, -25f, -8.1f, -29.8f, -20.3f)
                reflectiveCurveToRelative(-1.6f, -26.2f, 8f, -35.1f)
                lineToRelative(224f, -208f)
                lineToRelative(2.4f, -2f)
                close()
                moveTo(553.4f, 339.1f)
                curveToRelative(-7.1f, -5.2f, -17.1f, -3.6f, -22.3f, 3.5f)
                lineToRelative(-53f, 72.8f)
                lineToRelative(-26.7f, -26.8f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                curveToRelative(-6.2f, 6.2f, -6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(40f, 40f)
                curveToRelative(3.3f, 3.3f, 7.9f, 5f, 12.6f, 4.7f)
                reflectiveCurveToRelative(8.9f, -2.8f, 11.7f, -6.6f)
                lineToRelative(64f, -88f)
                curveToRelative(5.2f, -7.1f, 3.6f, -17.1f, -3.5f, -22.3f)
                close()
            }
        }.build()
        return _HouseCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _HouseCircleCheck: ImageVector? = null
