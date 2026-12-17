package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RoadCircleXmark: ImageVector
    get() {
        if (_RoadCircleXmark != null) {
            return _RoadCircleXmark!!
        }
        _RoadCircleXmark = ImageVector.Builder(
            name = "RoadCircleXmark",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(287.9f, 32f)
                lineToRelative(-76.2f, 0f)
                curveToRelative(-29.4f, 0f, -55.1f, 20.1f, -62.1f, 48.6f)
                lineTo(65.4f, 420.5f)
                curveTo(57.9f, 450.7f, 80.8f, 480f, 112f, 480f)
                lineToRelative(209.4f, 0f)
                curveToRelative(-11.2f, -24.4f, -17.4f, -51.4f, -17.4f, -80f)
                curveToRelative(0f, -28.6f, 6.2f, -55.7f, 17.4f, -80f)
                curveToRelative(-0.5f, 0f, -1f, 0f, -1.6f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 49.2f)
                curveToRelative(35.2f, -40f, 86.7f, -65.2f, 144.2f, -65.2f)
                curveToRelative(9f, 0f, 17.8f, 0.6f, 26.4f, 1.8f)
                lineToRelative(-32f, -129.2f)
                curveTo(483.4f, 52.1f, 457.8f, 32f, 428.3f, 32f)
                lineToRelative(-76.5f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                close()
                moveTo(496f, 544f)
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
        return _RoadCircleXmark!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCircleXmark: ImageVector? = null
