package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FilterCircleXmark: ImageVector
    get() {
        if (_FilterCircleXmark != null) {
            return _FilterCircleXmark!!
        }
        _FilterCircleXmark = ImageVector.Builder(
            name = "FilterCircleXmark",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 64f)
                curveTo(19.1f, 64f, 7.4f, 71.8f, 2.4f, 83.8f)
                reflectiveCurveTo(0.2f, 109.5f, 9.4f, 118.6f)
                lineTo(192f, 301.3f)
                lineTo(192f, 416f)
                curveToRelative(0f, 8.5f, 3.4f, 16.6f, 9.4f, 22.6f)
                lineToRelative(64f, 64f)
                curveToRelative(2.5f, 2.5f, 5.3f, 4.5f, 8.3f, 6f)
                curveToRelative(-21.2f, -30.9f, -33.6f, -68.3f, -33.6f, -108.6f)
                curveToRelative(0f, -99.4f, 75.5f, -181.1f, 172.3f, -191f)
                lineToRelative(90.4f, -90.4f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(492.9f, 64f, 480f, 64f)
                lineTo(32f, 64f)
                close()
                moveTo(432f, 544f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, -288f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, 288f)
                close()
                moveToRelative(59.3f, -180.7f)
                lineToRelative(-36.7f, 36.7f)
                lineToRelative(36.7f, 36.7f)
                curveToRelative(6.2f, 6.2f, 6.2f, 16.4f, 0f, 22.6f)
                reflectiveCurveToRelative(-16.4f, 6.2f, -22.6f, 0f)
                lineToRelative(-36.7f, -36.7f)
                lineToRelative(-36.7f, 36.7f)
                curveToRelative(-6.2f, 6.2f, -16.4f, 6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, -16.4f, 0f, -22.6f)
                lineToRelative(36.7f, -36.7f)
                lineToRelative(-36.7f, -36.7f)
                curveToRelative(-6.2f, -6.2f, -6.2f, -16.4f, 0f, -22.6f)
                reflectiveCurveToRelative(16.4f, -6.2f, 22.6f, 0f)
                lineToRelative(36.7f, 36.7f)
                lineToRelative(36.7f, -36.7f)
                curveToRelative(6.2f, -6.2f, 16.4f, -6.2f, 22.6f, 0f)
                reflectiveCurveToRelative(6.2f, 16.4f, 0f, 22.6f)
                close()
            }
        }.build()
        return _FilterCircleXmark!!
    }

@Suppress("ObjectPropertyName")
private var _FilterCircleXmark: ImageVector? = null
