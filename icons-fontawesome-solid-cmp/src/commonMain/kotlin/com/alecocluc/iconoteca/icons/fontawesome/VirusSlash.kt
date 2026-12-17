package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VirusSlash: ImageVector
    get() {
        if (_VirusSlash != null) {
            return _VirusSlash!!
        }
        _VirusSlash = ImageVector.Builder(
            name = "VirusSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-88.6f, -88.6f)
                curveToRelative(1.7f, -12.1f, -2f, -24.8f, -11.3f, -34f)
                curveToRelative(-31.2f, -31.2f, -9.1f, -84.5f, 35f, -84.5f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                reflectiveCurveToRelative(-17.9f, -40f, -40f, -40f)
                curveToRelative(-44.1f, 0f, -66.1f, -53.3f, -35f, -84.5f)
                curveToRelative(15.6f, -15.6f, 15.6f, -40.9f, 0f, -56.6f)
                reflectiveCurveToRelative(-40.9f, -15.6f, -56.6f, 0f)
                curveToRelative(-31.2f, 31.2f, -84.5f, 9.1f, -84.5f, -35f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                reflectiveCurveToRelative(-40f, 17.9f, -40f, 40f)
                curveToRelative(0f, 44.1f, -53.3f, 66.1f, -84.5f, 35f)
                curveToRelative(-9.3f, -9.3f, -22f, -13f, -34f, -11.3f)
                lineTo(41f, -24.9f)
                close()
                moveTo(72f, 216f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                reflectiveCurveToRelative(17.9f, 40f, 40f, 40f)
                curveToRelative(44.1f, 0f, 66.1f, 53.3f, 35f, 84.5f)
                curveToRelative(-15.6f, 15.6f, -15.6f, 40.9f, 0f, 56.6f)
                reflectiveCurveToRelative(40.9f, 15.6f, 56.6f, 0f)
                curveToRelative(31.2f, -31.2f, 84.5f, -9.1f, 84.5f, 35f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                reflectiveCurveToRelative(40f, -17.9f, 40f, -40f)
                curveToRelative(0f, -21.4f, 12.6f, -37.6f, 29.1f, -45.1f)
                lineToRelative(-240f, -240f)
                curveTo(109.6f, 203.4f, 93.4f, 216f, 72f, 216f)
                close()
            }
        }.build()
        return _VirusSlash!!
    }

@Suppress("ObjectPropertyName")
private var _VirusSlash: ImageVector? = null
