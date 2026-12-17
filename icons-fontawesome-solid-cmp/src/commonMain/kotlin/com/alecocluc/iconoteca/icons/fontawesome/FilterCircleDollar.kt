package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FilterCircleDollar: ImageVector
    get() {
        if (_FilterCircleDollar != null) {
            return _FilterCircleDollar!!
        }
        _FilterCircleDollar = ImageVector.Builder(
            name = "FilterCircleDollar",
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
                moveTo(576f, 400f)
                arcToRelative(144f, 144f, 0f, true, false, -288f, 0f)
                arcToRelative(144f, 144f, 0f, true, false, 288f, 0f)
                close()
                moveTo(416f, 320f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 8f)
                lineToRelative(16f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineToRelative(-45.8f, 0f)
                curveToRelative(-5.6f, 0f, -10.2f, 4.6f, -10.2f, 10.2f)
                curveToRelative(0f, 4.9f, 3.5f, 9.1f, 8.3f, 10f)
                lineToRelative(45f, 8.2f)
                curveToRelative(20f, 3.6f, 34.6f, 21.1f, 34.6f, 41.5f)
                curveToRelative(0f, 23.3f, -18.9f, 42.2f, -42.2f, 42.2f)
                lineToRelative(-5.8f, 0f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -8f)
                lineToRelative(-16f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                lineToRelative(53.8f, 0f)
                curveToRelative(5.6f, 0f, 10.2f, -4.6f, 10.2f, -10.2f)
                curveToRelative(0f, -4.9f, -3.5f, -9.1f, -8.3f, -10f)
                lineToRelative(-45f, -8.2f)
                curveToRelative(-20f, -3.6f, -34.6f, -21.1f, -34.6f, -41.5f)
                curveToRelative(0f, -22.6f, 17.7f, -41f, 40f, -42.1f)
                lineToRelative(0f, -8.1f)
                close()
            }
        }.build()
        return _FilterCircleDollar!!
    }

@Suppress("ObjectPropertyName")
private var _FilterCircleDollar: ImageVector? = null
