package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RoadCircleCheck: ImageVector
    get() {
        if (_RoadCircleCheck != null) {
            return _RoadCircleCheck!!
        }
        _RoadCircleCheck = ImageVector.Builder(
            name = "RoadCircleCheck",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 32f)
                lineToRelative(-76.3f, 0f)
                curveToRelative(-29.4f, 0f, -55.1f, 20.1f, -62.1f, 48.6f)
                lineTo(65.4f, 420.5f)
                curveTo(57.9f, 450.7f, 80.8f, 480f, 112f, 480f)
                lineToRelative(209.4f, 0f)
                curveToRelative(-11.2f, -24.4f, -17.4f, -51.4f, -17.4f, -80f)
                curveToRelative(0f, -28.6f, 6.2f, -55.7f, 17.4f, -80f)
                curveToRelative(-0.5f, 0f, -1f, 0f, -1.5f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 49f)
                curveToRelative(35.2f, -39.9f, 86.7f, -65f, 144f, -65f)
                curveToRelative(9f, 0f, 17.8f, 0.6f, 26.5f, 1.8f)
                lineToRelative(-32f, -129.2f)
                curveTo(483.4f, 52.1f, 457.8f, 32f, 428.3f, 32f)
                lineToRelative(-76.4f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                close()
                moveTo(640f, 400f)
                arcToRelative(144f, 144f, 0f, true, false, -288f, 0f)
                arcToRelative(144f, 144f, 0f, true, false, 288f, 0f)
                close()
                moveToRelative(-86.6f, -60.9f)
                curveToRelative(7.1f, 5.2f, 8.7f, 15.2f, 3.5f, 22.3f)
                lineToRelative(-64f, 88f)
                curveToRelative(-2.8f, 3.8f, -7f, 6.2f, -11.7f, 6.5f)
                reflectiveCurveToRelative(-9.3f, -1.3f, -12.6f, -4.6f)
                lineToRelative(-40f, -40f)
                curveToRelative(-6.2f, -6.2f, -6.2f, -16.4f, 0f, -22.6f)
                reflectiveCurveToRelative(16.4f, -6.2f, 22.6f, 0f)
                lineToRelative(26.8f, 26.8f)
                lineToRelative(53f, -72.9f)
                curveToRelative(5.2f, -7.1f, 15.2f, -8.7f, 22.4f, -3.5f)
                close()
            }
        }.build()
        return _RoadCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _RoadCircleCheck: ImageVector? = null
