package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Sailboat: ImageVector
    get() {
        if (_Sailboat != null) {
            return _Sailboat!!
        }
        _Sailboat = ImageVector.Builder(
            name = "Sailboat",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 35.9f)
                lineToRelative(0f, 348.1f)
                lineToRelative(-224f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                curveToRelative(0f, 61.9f, 50.1f, 112f, 112f, 112f)
                lineToRelative(288f, 0f)
                curveToRelative(61.9f, 0f, 112f, -50.1f, 112f, -112f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-208f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(161.7f, 0f)
                curveToRelative(12.9f, 0f, 20.5f, -14.4f, 13.2f, -25f)
                lineTo(269.2f, 26.9f)
                curveToRelative(-8.9f, -13f, -29.2f, -6.7f, -29.2f, 9f)
                close()
                moveTo(192f, 320f)
                lineToRelative(0f, -184.2f)
                curveToRelative(0f, -16.1f, -21f, -22.1f, -29.6f, -8.5f)
                lineTo(47.3f, 311.5f)
                curveToRelative(-6.7f, 10.7f, 1f, 24.5f, 13.6f, 24.5f)
                lineTo(176f, 336f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                close()
            }
        }.build()
        return _Sailboat!!
    }

@Suppress("ObjectPropertyName")
private var _Sailboat: ImageVector? = null
