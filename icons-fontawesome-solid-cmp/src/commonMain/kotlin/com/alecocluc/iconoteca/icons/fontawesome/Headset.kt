package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Headset: ImageVector
    get() {
        if (_Headset != null) {
            return _Headset!!
        }
        _Headset = ImageVector.Builder(
            name = "Headset",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 64f)
                curveToRelative(-79f, 0f, -144.7f, 57.3f, -157.7f, 132.7f)
                curveToRelative(9.3f, -3f, 19.3f, -4.7f, 29.7f, -4.7f)
                lineToRelative(16f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-16f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineToRelative(0f, -64f)
                curveTo(0f, 100.3f, 100.3f, 0f, 224f, 0f)
                reflectiveCurveTo(448f, 100.3f, 448f, 224f)
                lineToRelative(0f, 168.1f)
                curveToRelative(0f, 66.3f, -53.8f, 120f, -120.1f, 120f)
                lineToRelative(-87.9f, -0.1f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                reflectiveCurveToRelative(21.5f, -48f, 48f, -48f)
                lineToRelative(32f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 0f)
                lineToRelative(40f, 0f)
                curveToRelative(39.8f, 0f, 72f, -32.2f, 72f, -72f)
                lineToRelative(0f, -20.9f)
                curveToRelative(-14.1f, 8.2f, -30.5f, 12.8f, -48f, 12.8f)
                lineToRelative(-16f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(16f, 0f)
                curveToRelative(10.4f, 0f, 20.3f, 1.6f, 29.7f, 4.7f)
                curveToRelative(-13f, -75.3f, -78.6f, -132.7f, -157.7f, -132.7f)
                close()
            }
        }.build()
        return _Headset!!
    }

@Suppress("ObjectPropertyName")
private var _Headset: ImageVector? = null
