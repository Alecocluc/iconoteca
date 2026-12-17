package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonCircleCheck: ImageVector
    get() {
        if (_PersonCircleCheck != null) {
            return _PersonCircleCheck!!
        }
        _PersonCircleCheck = ImageVector.Builder(
            name = "PersonCircleCheck",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 24f)
                arcToRelative(56f, 56f, 0f, true, false, -112f, 0f)
                arcToRelative(56f, 56f, 0f, true, false, 112f, 0f)
                close()
                moveToRelative(24f, 212.7f)
                lineTo(341f, 286.6f)
                curveToRelative(12.8f, -17.5f, 28.5f, -32.7f, 46.3f, -45f)
                lineToRelative(-56.2f, -75.7f)
                curveTo(306f, 132f, 266.3f, 112f, 224f, 112f)
                reflectiveCurveToRelative(-82f, 20f, -107.2f, 53.9f)
                lineToRelative(-70.5f, 95f)
                curveToRelative(-10.5f, 14.2f, -7.6f, 34.2f, 6.6f, 44.8f)
                reflectiveCurveToRelative(34.2f, 7.6f, 44.8f, -6.6f)
                lineTo(144f, 236.7f)
                lineTo(144f, 512f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -275.3f)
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
        return _PersonCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleCheck: ImageVector? = null
