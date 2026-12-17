package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandPointer: ImageVector
    get() {
        if (_HandPointer != null) {
            return _HandPointer!!
        }
        _HandPointer = ImageVector.Builder(
            name = "HandPointer",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 40f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                reflectiveCurveToRelative(40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 148.2f)
                curveToRelative(8.5f, -7.6f, 19.7f, -12.2f, 32f, -12.2f)
                curveToRelative(20.6f, 0f, 38.2f, 13f, 45f, 31.2f)
                curveToRelative(8.8f, -9.3f, 21.2f, -15.2f, 35f, -15.2f)
                curveToRelative(25.3f, 0f, 46f, 19.5f, 47.9f, 44.3f)
                curveToRelative(8.5f, -7.7f, 19.8f, -12.3f, 32.1f, -12.3f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 70.7f, -57.3f, 128f, -128f, 128f)
                lineToRelative(-85.3f, 0f)
                curveToRelative(-5f, 0f, -9.9f, -0.3f, -14.7f, -1f)
                curveToRelative(-55.3f, -5.6f, -106.2f, -34f, -140f, -79f)
                lineTo(8f, 336f)
                curveToRelative(-13.3f, -17.7f, -9.7f, -42.7f, 8f, -56f)
                reflectiveCurveToRelative(42.7f, -9.7f, 56f, 8f)
                lineToRelative(56f, 74.7f)
                lineToRelative(0f, -322.7f)
                close()
                moveTo(240f, 304f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                reflectiveCurveToRelative(-16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -96f)
                close()
                moveToRelative(48f, -16f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                close()
                moveToRelative(80f, 16f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                reflectiveCurveToRelative(-16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -96f)
                close()
            }
        }.build()
        return _HandPointer!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointer: ImageVector? = null
