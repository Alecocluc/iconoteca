package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseCircleXmark: ImageVector
    get() {
        if (_HouseCircleXmark != null) {
            return _HouseCircleXmark!!
        }
        _HouseCircleXmark = ImageVector.Builder(
            name = "HouseCircleXmark",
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
                curveToRelative(-78.6f, 0f, -146.2f, 47.2f, -175.9f, 114.8f)
                curveToRelative(-5f, -1.8f, -10.5f, -2.8f, -16.1f, -2.8f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 96f)
                lineToRelative(90.9f, 0f)
                curveToRelative(6.1f, 17.3f, 14.6f, 33.4f, 25.2f, 48f)
                lineTo(144f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -176f)
                lineToRelative(-16f, 0f)
                curveToRelative(-13.2f, 0f, -25f, -8.1f, -29.8f, -20.3f)
                reflectiveCurveToRelative(-1.6f, -26.2f, 8f, -35.1f)
                lineToRelative(224f, -208f)
                lineToRelative(2.4f, -2f)
                close()
                moveTo(555.3f, 340.7f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                lineToRelative(-36.7f, 36.7f)
                lineToRelative(-36.7f, -36.7f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(36.7f, 36.7f)
                lineToRelative(-36.7f, 36.7f)
                curveToRelative(-6.2f, 6.2f, -6.2f, 16.4f, 0f, 22.6f)
                reflectiveCurveToRelative(16.4f, 6.2f, 22.6f, 0f)
                lineToRelative(36.7f, -36.7f)
                lineToRelative(36.7f, 36.7f)
                curveToRelative(6.2f, 6.2f, 16.4f, 6.2f, 22.6f, 0f)
                reflectiveCurveToRelative(6.2f, -16.4f, 0f, -22.6f)
                lineToRelative(-36.7f, -36.7f)
                lineToRelative(36.7f, -36.7f)
                curveToRelative(6.2f, -6.2f, 6.2f, -16.4f, 0f, -22.6f)
                close()
            }
        }.build()
        return _HouseCircleXmark!!
    }

@Suppress("ObjectPropertyName")
private var _HouseCircleXmark: ImageVector? = null
