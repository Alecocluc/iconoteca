package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TruckPlane: ImageVector
    get() {
        if (_TruckPlane != null) {
            return _TruckPlane!!
        }
        _TruckPlane = ImageVector.Builder(
            name = "TruckPlane",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 48f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 32.5f, 12.1f, 62.1f, 32f, 84.7f)
                lineToRelative(0f, 27.3f)
                curveToRelative(0f, 7.1f, 0.9f, 14.1f, 2.7f, 20.7f)
                lineTo(192f, 480f)
                lineTo(83.9f, 507f)
                curveTo(73.8f, 509.6f, 64f, 501.9f, 64f, 491.5f)
                lineToRelative(0f, -19.8f)
                curveToRelative(0f, -4.9f, 2.2f, -9.5f, 6f, -12.5f)
                lineToRelative(74f, -59.2f)
                lineToRelative(0f, -57.6f)
                lineToRelative(-122.1f, 48.8f)
                curveTo(11.4f, 395.4f, 0f, 387.7f, 0f, 376.4f)
                lineToRelative(0f, -44f)
                curveToRelative(0f, -8f, 3f, -15.6f, 8.3f, -21.5f)
                lineTo(144f, 161.6f)
                lineTo(144f, 48f)
                close()
                moveToRelative(224f, 80f)
                lineToRelative(192f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 26.2f, -12.6f, 49.4f, -32f, 64f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-160f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -48f)
                curveToRelative(-19.4f, -14.6f, -32f, -37.8f, -32f, -64f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                close()
                moveToRelative(0f, 176f)
                lineToRelative(192f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-128f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                close()
                moveToRelative(0f, 88f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(216f, -24f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _TruckPlane!!
    }

@Suppress("ObjectPropertyName")
private var _TruckPlane: ImageVector? = null
