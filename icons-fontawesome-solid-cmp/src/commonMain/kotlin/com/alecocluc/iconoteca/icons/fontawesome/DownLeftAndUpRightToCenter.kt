package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DownLeftAndUpRightToCenter: ImageVector
    get() {
        if (_DownLeftAndUpRightToCenter != null) {
            return _DownLeftAndUpRightToCenter!!
        }
        _DownLeftAndUpRightToCenter = ImageVector.Builder(
            name = "DownLeftAndUpRightToCenter",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(439.5f, 7f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(32f, 32f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-87f, 87f)
                lineToRelative(39f, 39f)
                curveToRelative(6.9f, 6.9f, 8.9f, 17.2f, 5.2f, 26.2f)
                reflectiveCurveTo(450.2f, 240f, 440.5f, 240f)
                lineToRelative(-144f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -9.7f, 5.8f, -18.5f, 14.8f, -22.2f)
                reflectiveCurveToRelative(19.3f, -1.7f, 26.2f, 5.2f)
                lineToRelative(39f, 39f)
                lineToRelative(87f, -87f)
                close()
                moveTo(72.5f, 272f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 9.7f, -5.8f, 18.5f, -14.8f, 22.2f)
                reflectiveCurveToRelative(-19.3f, 1.7f, -26.2f, -5.2f)
                lineToRelative(-39f, -39f)
                lineToRelative(-87f, 87f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-32f, -32f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(87f, -87f)
                lineToRelative(-39f, -39f)
                curveToRelative(-6.9f, -6.9f, -8.9f, -17.2f, -5.2f, -26.2f)
                reflectiveCurveTo(62.8f, 272f, 72.5f, 272f)
                close()
            }
        }.build()
        return _DownLeftAndUpRightToCenter!!
    }

@Suppress("ObjectPropertyName")
private var _DownLeftAndUpRightToCenter: ImageVector? = null
