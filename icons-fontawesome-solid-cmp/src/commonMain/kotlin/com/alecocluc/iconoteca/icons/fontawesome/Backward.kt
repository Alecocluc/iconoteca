package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Backward: ImageVector
    get() {
        if (_Backward != null) {
            return _Backward!!
        }
        _Backward = ImageVector.Builder(
            name = "Backward",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.3f, 43.1f)
                curveTo(215.9f, 32f, 233f, 28.9f, 247.7f, 35.2f)
                reflectiveCurveTo(272f, 56f, 272f, 72f)
                lineToRelative(0f, 136.3f)
                lineToRelative(172.3f, -165.1f)
                curveTo(455.9f, 32f, 473f, 28.9f, 487.7f, 35.2f)
                reflectiveCurveTo(512f, 56f, 512f, 72f)
                lineToRelative(0f, 368f)
                curveToRelative(0f, 16f, -9.6f, 30.5f, -24.3f, 36.8f)
                reflectiveCurveToRelative(-31.8f, 3.2f, -43.4f, -7.9f)
                lineTo(272f, 303.7f)
                lineTo(272f, 440f)
                curveToRelative(0f, 16f, -9.6f, 30.5f, -24.3f, 36.8f)
                reflectiveCurveToRelative(-31.8f, 3.2f, -43.4f, -7.9f)
                lineToRelative(-192f, -184f)
                curveTo(4.5f, 277.3f, 0f, 266.9f, 0f, 256f)
                reflectiveCurveToRelative(4.5f, -21.3f, 12.3f, -28.9f)
                lineToRelative(192f, -184f)
                close()
            }
        }.build()
        return _Backward!!
    }

@Suppress("ObjectPropertyName")
private var _Backward: ImageVector? = null
