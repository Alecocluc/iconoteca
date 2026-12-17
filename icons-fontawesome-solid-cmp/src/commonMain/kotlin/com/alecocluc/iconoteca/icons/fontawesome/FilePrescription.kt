package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FilePrescription: ImageVector
    get() {
        if (_FilePrescription != null) {
            return _FilePrescription!!
        }
        _FilePrescription = ImageVector.Builder(
            name = "FilePrescription",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(213.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(365.3f, 125.3f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(384f, 448f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveToRelative(208f, -5.5f)
                lineToRelative(0f, 93.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineTo(325.5f, 176f)
                lineTo(208f, 58.5f)
                close()
                moveTo(88f, 192f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -40f)
                lineToRelative(22.5f, 0f)
                lineToRelative(58.4f, 55f)
                lineToRelative(-33.4f, 31.6f)
                curveToRelative(-9.6f, 9.1f, -10.1f, 24.3f, -0.9f, 33.9f)
                reflectiveCurveToRelative(24.3f, 10.1f, 33.9f, 0.9f)
                lineToRelative(35.4f, -33.5f)
                lineToRelative(35.6f, 33.5f)
                curveToRelative(9.7f, 9.1f, 24.8f, 8.6f, 33.9f, -1f)
                reflectiveCurveToRelative(8.6f, -24.8f, -1f, -33.9f)
                lineToRelative(-33.6f, -31.6f)
                lineToRelative(33.6f, -31.8f)
                curveToRelative(9.6f, -9.1f, 10.1f, -24.3f, 0.9f, -33.9f)
                reflectiveCurveToRelative(-24.3f, -10.1f, -33.9f, -0.9f)
                lineToRelative(-35.7f, 33.7f)
                lineToRelative(-40.9f, -38.5f)
                curveToRelative(12.9f, -11.7f, 21.1f, -28.6f, 21.1f, -47.5f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-56f, 0f)
                close()
                moveToRelative(32f, 80f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineToRelative(-24f, 0f)
                close()
            }
        }.build()
        return _FilePrescription!!
    }

@Suppress("ObjectPropertyName")
private var _FilePrescription: ImageVector? = null
