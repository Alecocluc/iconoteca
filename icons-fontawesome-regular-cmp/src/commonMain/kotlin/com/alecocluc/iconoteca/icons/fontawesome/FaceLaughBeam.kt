package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceLaughBeam: ImageVector
    get() {
        if (_FaceLaughBeam != null) {
            return _FaceLaughBeam!!
        }
        _FaceLaughBeam = ImageVector.Builder(
            name = "FaceLaughBeam",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, false, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, false, 416f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(118.3f, 58.2f)
                curveToRelative(-4.2f, -13.7f, 7.1f, -26.2f, 21.4f, -26.2f)
                lineToRelative(232.6f, 0f)
                curveToRelative(14.3f, 0f, 25.6f, 12.5f, 21.4f, 26.2f)
                curveToRelative(-18f, 58.9f, -72.9f, 101.8f, -137.7f, 101.8f)
                reflectiveCurveTo(136.3f, 373.1f, 118.3f, 314.2f)
                close()
                moveTo(176f, 180f)
                curveToRelative(-15.5f, 0f, -28f, 12.5f, -28f, 28f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -37.6f, 30.4f, -68f, 68f, -68f)
                reflectiveCurveToRelative(68f, 30.4f, 68f, 68f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -15.5f, -12.5f, -28f, -28f, -28f)
                close()
                moveToRelative(132f, 28f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -37.6f, 30.4f, -68f, 68f, -68f)
                reflectiveCurveToRelative(68f, 30.4f, 68f, 68f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -15.5f, -12.5f, -28f, -28f, -28f)
                reflectiveCurveToRelative(-28f, 12.5f, -28f, 28f)
                close()
            }
        }.build()
        return _FaceLaughBeam!!
    }

@Suppress("ObjectPropertyName")
private var _FaceLaughBeam: ImageVector? = null
