package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tornado: ImageVector
    get() {
        if (_Tornado != null) {
            return _Tornado!!
        }
        _Tornado = ImageVector.Builder(
            name = "Tornado",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                lineTo(0f, 45.6f)
                curveTo(0f, 62.7f, 1.7f, 79.6f, 5f, 96f)
                lineToRelative(352.8f, 0f)
                curveToRelative(3.2f, -6.9f, 7.5f, -13.3f, 13f, -18.8f)
                lineToRelative(38.6f, -38.6f)
                curveToRelative(4.2f, -4.2f, 6.6f, -10f, 6.6f, -16f)
                curveToRelative(0f, -12.5f, -10.1f, -22.6f, -22.6f, -22.6f)
                lineTo(32f, 0f)
                curveTo(14.3f, 0f, 0f, 14.3f, 0f, 32f)
                close()
                moveTo(355.7f, 144f)
                lineToRelative(-336f, 0f)
                curveToRelative(12.4f, 29.7f, 30.2f, 56.8f, 52.7f, 80f)
                lineToRelative(339.6f, 0f)
                lineToRelative(-47.2f, -62.9f)
                curveToRelative(-3.9f, -5.2f, -7f, -11f, -9.2f, -17.1f)
                close()
                moveTo(242.6f, 334.7f)
                curveToRelative(8.2f, 4.8f, 15.8f, 10.7f, 22.5f, 17.3f)
                lineTo(445f, 352f)
                curveToRelative(2f, -9.8f, 3f, -19.9f, 3f, -30.1f)
                curveToRelative(0f, -17.1f, -2.9f, -34f, -8.6f, -49.9f)
                lineTo(136f, 272f)
                lineTo(242.6f, 334.7f)
                close()
                moveTo(294.3f, 400f)
                curveToRelative(5.3f, 17f, 6.5f, 35.2f, 3.6f, 53f)
                lineToRelative(-5.9f, 35.7f)
                curveToRelative(-2f, 12.2f, 7.4f, 23.4f, 19.8f, 23.4f)
                curveToRelative(5.3f, 0f, 10.4f, -2.1f, 14.2f, -5.9f)
                lineToRelative(78.2f, -78.2f)
                curveToRelative(8.5f, -8.5f, 15.8f, -17.8f, 21.9f, -27.9f)
                lineToRelative(-131.8f, 0f)
                close()
            }
        }.build()
        return _Tornado!!
    }

@Suppress("ObjectPropertyName")
private var _Tornado: ImageVector? = null
