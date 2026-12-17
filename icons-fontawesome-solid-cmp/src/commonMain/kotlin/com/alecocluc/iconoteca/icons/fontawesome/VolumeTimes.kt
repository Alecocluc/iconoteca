package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VolumeTimes: ImageVector
    get() {
        if (_VolumeTimes != null) {
            return _VolumeTimes!!
        }
        _VolumeTimes = ImageVector.Builder(
            name = "VolumeTimes",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 352f)
                lineToRelative(48f, 0f)
                lineToRelative(134.1f, 119.2f)
                curveToRelative(6.4f, 5.7f, 14.6f, 8.8f, 23.1f, 8.8f)
                curveToRelative(19.2f, 0f, 34.8f, -15.6f, 34.8f, -34.8f)
                lineToRelative(0f, -378.4f)
                curveToRelative(0f, -19.2f, -15.6f, -34.8f, -34.8f, -34.8f)
                curveToRelative(-8.5f, 0f, -16.7f, 3.1f, -23.1f, 8.8f)
                lineTo(96f, 160f)
                lineTo(48f, 160f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                close()
                moveTo(367f, 175f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(47f, 47f)
                lineToRelative(-47f, 47f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(47f, -47f)
                lineToRelative(47f, 47f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-47f, -47f)
                lineToRelative(47f, -47f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-47f, 47f)
                lineToRelative(-47f, -47f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                close()
            }
        }.build()
        return _VolumeTimes!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeTimes: ImageVector? = null
