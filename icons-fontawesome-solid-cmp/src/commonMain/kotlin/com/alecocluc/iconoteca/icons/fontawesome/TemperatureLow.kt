package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TemperatureLow: ImageVector
    get() {
        if (_TemperatureLow != null) {
            return _TemperatureLow!!
        }
        _TemperatureLow = ImageVector.Builder(
            name = "TemperatureLow",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 96f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                lineToRelative(0f, 164.7f)
                curveToRelative(29.5f, 26.4f, 48f, 64.7f, 48f, 107.3f)
                curveToRelative(0f, 79.5f, -64.5f, 144f, -144f, 144f)
                reflectiveCurveTo(48f, 447.5f, 48f, 368f)
                curveToRelative(0f, -42.6f, 18.5f, -81f, 48f, -107.3f)
                lineTo(96f, 96f)
                close()
                moveToRelative(96f, 336f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                curveToRelative(0f, -26.9f, -16.5f, -49.9f, -40f, -59.3f)
                lineToRelative(0f, -28.7f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 28.7f)
                curveToRelative(-23.5f, 9.5f, -40f, 32.5f, -40f, 59.3f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                close()
                moveTo(464f, 80f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveTo(352f, 80f)
                arcToRelative(80f, 80f, 0f, true, true, 160f, 0f)
                arcToRelative(80f, 80f, 0f, true, true, -160f, 0f)
                close()
            }
        }.build()
        return _TemperatureLow!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureLow: ImageVector? = null
