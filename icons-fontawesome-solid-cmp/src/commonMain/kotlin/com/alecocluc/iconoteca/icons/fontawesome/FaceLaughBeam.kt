package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceLaughBeam: ImageVector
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
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(101.6f, 314f)
                curveToRelative(-3.7f, -13.7f, 7.5f, -26f, 21.7f, -26f)
                lineToRelative(265.4f, 0f)
                curveToRelative(14.2f, 0f, 25.4f, 12.3f, 21.7f, 26f)
                curveToRelative(-18.5f, 68f, -80.6f, 118f, -154.4f, 118f)
                reflectiveCurveTo(120f, 382f, 101.6f, 314f)
                close()
                moveTo(176f, 164f)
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
