package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SchoolCircleCheck: ImageVector
    get() {
        if (_SchoolCircleCheck != null) {
            return _SchoolCircleCheck!!
        }
        _SchoolCircleCheck = ImageVector.Builder(
            name = "SchoolCircleCheck",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 128f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(276f, 0f)
                curveToRelative(-10.5f, -14.6f, -19f, -30.7f, -25.1f, -48f)
                lineToRelative(-90.9f, 0f)
                lineToRelative(0f, -88f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                lineToRelative(48f, 0f)
                curveToRelative(1f, 0f, 1.9f, 0f, 2.9f, 0.1f)
                curveToRelative(26.3f, -74.6f, 97.5f, -128.1f, 181.1f, -128.1f)
                curveToRelative(28.6f, 0f, 55.6f, 6.2f, 80f, 17.4f)
                lineToRelative(0f, -33.4f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-64f, 0f)
                lineToRelative(-127.9f, -115.1f)
                curveToRelative(-18.3f, -16.4f, -46f, -16.4f, -64.2f, 0f)
                lineTo(128f, 128f)
                lineTo(64f, 128f)
                close()
                moveToRelative(64f, 240f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                close()
                moveTo(112f, 256f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                close()
                moveTo(288f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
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
        return _SchoolCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _SchoolCircleCheck: ImageVector? = null
