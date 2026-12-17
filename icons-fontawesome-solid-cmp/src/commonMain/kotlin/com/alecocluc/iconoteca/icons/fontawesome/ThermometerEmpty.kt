package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ThermometerEmpty: ImageVector
    get() {
        if (_ThermometerEmpty != null) {
            return _ThermometerEmpty!!
        }
        _ThermometerEmpty = ImageVector.Builder(
            name = "ThermometerEmpty",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 96f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                lineToRelative(0f, 164.7f)
                curveToRelative(29.5f, 26.4f, 48f, 64.7f, 48f, 107.3f)
                curveToRelative(0f, 79.5f, -64.5f, 144f, -144f, 144f)
                reflectiveCurveTo(16f, 447.5f, 16f, 368f)
                curveToRelative(0f, -42.6f, 18.5f, -81f, 48f, -107.3f)
                lineTo(64f, 96f)
                close()
                moveToRelative(96f, 336f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                reflectiveCurveToRelative(-28.7f, -64f, -64f, -64f)
                reflectiveCurveToRelative(-64f, 28.7f, -64f, 64f)
                reflectiveCurveToRelative(28.7f, 64f, 64f, 64f)
                close()
            }
        }.build()
        return _ThermometerEmpty!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerEmpty: ImageVector? = null
