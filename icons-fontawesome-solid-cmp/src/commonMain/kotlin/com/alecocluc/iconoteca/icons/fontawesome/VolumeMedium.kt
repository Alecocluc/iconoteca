package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VolumeMedium: ImageVector
    get() {
        if (_VolumeMedium != null) {
            return _VolumeMedium!!
        }
        _VolumeMedium = ImageVector.Builder(
            name = "VolumeMedium",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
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
                moveTo(441.1f, 107f)
                curveToRelative(-10.3f, -8.4f, -25.4f, -6.8f, -33.8f, 3.5f)
                reflectiveCurveToRelative(-6.8f, 25.4f, 3.5f, 33.8f)
                curveTo(443.3f, 170.7f, 464f, 210.9f, 464f, 256f)
                reflectiveCurveToRelative(-20.7f, 85.3f, -53.2f, 111.8f)
                curveToRelative(-10.3f, 8.4f, -11.8f, 23.5f, -3.5f, 33.8f)
                reflectiveCurveToRelative(23.5f, 11.8f, 33.8f, 3.5f)
                curveToRelative(43.2f, -35.2f, 70.9f, -88.9f, 70.9f, -149f)
                reflectiveCurveToRelative(-27.7f, -113.8f, -70.9f, -149f)
                close()
                moveToRelative(-60.5f, 74.5f)
                curveToRelative(-10.3f, -8.4f, -25.4f, -6.8f, -33.8f, 3.5f)
                reflectiveCurveToRelative(-6.8f, 25.4f, 3.5f, 33.8f)
                curveTo(361.1f, 227.6f, 368f, 241f, 368f, 256f)
                reflectiveCurveToRelative(-6.9f, 28.4f, -17.7f, 37.3f)
                curveToRelative(-10.3f, 8.4f, -11.8f, 23.5f, -3.5f, 33.8f)
                reflectiveCurveToRelative(23.5f, 11.8f, 33.8f, 3.5f)
                curveTo(402.1f, 312.9f, 416f, 286.1f, 416f, 256f)
                reflectiveCurveToRelative(-13.9f, -56.9f, -35.5f, -74.5f)
                close()
            }
        }.build()
        return _VolumeMedium!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeMedium: ImageVector? = null
