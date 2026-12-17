package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlaneArrival: ImageVector
    get() {
        if (_PlaneArrival != null) {
            return _PlaneArrival!!
        }
        _PlaneArrival = ImageVector.Builder(
            name = "PlaneArrival",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(386.6f, 193.1f)
                lineTo(265.9f, 3.7f)
                curveToRelative(-4.8f, -7.6f, -12.6f, -12.8f, -21.4f, -14.3f)
                lineToRelative(-43.1f, -7.6f)
                curveToRelative(-10.8f, -1.9f, -20.2f, 7.3f, -18.6f, 18.1f)
                lineToRelative(24f, 161.6f)
                lineToRelative(-105f, -18.5f)
                lineToRelative(-33.8f, -61.8f)
                curveTo(64.5f, 74.7f, 58.2f, 70.2f, 51.1f, 69f)
                lineTo(34f, 66f)
                curveToRelative(-9.8f, -1.7f, -18.8f, 5.9f, -18.8f, 15.8f)
                lineToRelative(0.6f, 106.3f)
                curveToRelative(0.2f, 30.9f, 22.4f, 57.3f, 52.9f, 62.7f)
                lineToRelative(13.5f, 2.4f)
                lineToRelative(0f, 0f)
                lineToRelative(417.6f, 73.6f)
                curveToRelative(30.5f, 5.4f, 59.5f, -15f, 64.9f, -45.4f)
                reflectiveCurveToRelative(-15f, -59.5f, -45.4f, -64.9f)
                lineTo(386.6f, 193.1f)
                close()
                moveTo(224f, 384f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveToRelative(131.2f, -15.3f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(512f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 448f)
                close()
            }
        }.build()
        return _PlaneArrival!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneArrival: ImageVector? = null
