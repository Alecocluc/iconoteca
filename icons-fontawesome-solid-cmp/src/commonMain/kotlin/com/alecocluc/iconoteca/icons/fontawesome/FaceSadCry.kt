package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceSadCry: ImageVector
    get() {
        if (_FaceSadCry != null) {
            return _FaceSadCry!!
        }
        _FaceSadCry = ImageVector.Builder(
            name = "FaceSadCry",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 493.4f)
                curveToRelative(-29.6f, 12f, -62.1f, 18.6f, -96f, 18.6f)
                reflectiveCurveToRelative(-66.4f, -6.6f, -96f, -18.6f)
                lineTo(160f, 296f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 171.7f)
                curveTo(44.4f, 421.6f, 0f, 344f, 0f, 256f)
                curveTo(0f, 114.6f, 114.6f, 0f, 256f, 0f)
                reflectiveCurveTo(512f, 114.6f, 512f, 256f)
                curveToRelative(0f, 88f, -44.4f, 165.6f, -112f, 211.7f)
                lineTo(400f, 296f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 197.4f)
                close()
                moveTo(152f, 196f)
                lineToRelative(16f, 0f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                reflectiveCurveToRelative(9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                curveToRelative(0f, -33.1f, -26.9f, -60f, -60f, -60f)
                lineToRelative(-16f, 0f)
                curveToRelative(-33.1f, 0f, -60f, 26.9f, -60f, 60f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                reflectiveCurveToRelative(9f, -20f, 20f, -20f)
                close()
                moveToRelative(172f, 20f)
                curveToRelative(0f, -11f, 9f, -20f, 20f, -20f)
                lineToRelative(16f, 0f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                reflectiveCurveToRelative(9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                curveToRelative(0f, -33.1f, -26.9f, -60f, -60f, -60f)
                lineToRelative(-16f, 0f)
                curveToRelative(-33.1f, 0f, -60f, 26.9f, -60f, 60f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                close()
                moveTo(208f, 336f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                reflectiveCurveToRelative(48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                reflectiveCurveToRelative(-48f, 21.5f, -48f, 48f)
                close()
            }
        }.build()
        return _FaceSadCry!!
    }

@Suppress("ObjectPropertyName")
private var _FaceSadCry: ImageVector? = null
