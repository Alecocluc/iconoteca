package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseMedicalCircleCheck: ImageVector
    get() {
        if (_HouseMedicalCircleCheck != null) {
            return _HouseMedicalCircleCheck!!
        }
        _HouseMedicalCircleCheck = ImageVector.Builder(
            name = "HouseMedicalCircleCheck",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(309.8f, 8.6f)
                curveToRelative(-12.3f, -11.4f, -31.3f, -11.4f, -43.5f, 0f)
                lineToRelative(-224f, 208f)
                curveToRelative(-9.6f, 9f, -12.8f, 22.9f, -8f, 35.1f)
                reflectiveCurveTo(50.8f, 272f, 64f, 272f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(196f, 0f)
                curveToRelative(-21.2f, -29.5f, -34.3f, -65.3f, -35.9f, -104f)
                lineTo(272f, 408f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -40f)
                lineToRelative(-40f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 40f)
                lineToRelative(20f, 0f)
                curveToRelative(34.9f, -48.5f, 91.7f, -80f, 156f, -80f)
                curveToRelative(10.7f, 0f, 21.1f, 0.9f, 31.3f, 2.5f)
                lineTo(309.8f, 8.6f)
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
        return _HouseMedicalCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _HouseMedicalCircleCheck: ImageVector? = null
