package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 32f)
                curveToRelative(13.5f, 0f, 26.3f, 5.6f, 35.4f, 15.6f)
                lineToRelative(176f, 192f)
                curveToRelative(12.9f, 14f, 16.2f, 34.3f, 8.6f, 51.8f)
                reflectiveCurveTo(419f, 320f, 400f, 320f)
                lineTo(48f, 320f)
                curveToRelative(-19f, 0f, -36.3f, -11.2f, -43.9f, -28.7f)
                reflectiveCurveToRelative(-4.3f, -37.7f, 8.6f, -51.8f)
                lineToRelative(176f, -192f)
                curveTo(197.7f, 37.6f, 210.5f, 32f, 224f, 32f)
                close()
                moveTo(0f, 432f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(352f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                reflectiveCurveToRelative(-21.5f, 48f, -48f, 48f)
                lineTo(48f, 480f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
