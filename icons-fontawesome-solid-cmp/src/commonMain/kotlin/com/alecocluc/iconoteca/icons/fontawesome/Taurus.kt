package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Taurus: ImageVector
    get() {
        if (_Taurus != null) {
            return _Taurus!!
        }
        _Taurus = ImageVector.Builder(
            name = "Taurus",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(336f, -16f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                curveToRelative(0f, 58.5f, -28.6f, 110.3f, -72.5f, 142.3f)
                curveToRelative(53.2f, 34.1f, 88.5f, 93.8f, 88.5f, 161.7f)
                curveToRelative(0f, 106f, -86f, 192f, -192f, 192f)
                reflectiveCurveTo(0f, 426f, 0f, 320f)
                curveTo(0f, 252.1f, 35.3f, 192.4f, 88.5f, 158.3f)
                curveTo(44.6f, 126.3f, 16f, 74.5f, 16f, 16f)
                curveTo(16f, -1.7f, 30.3f, -16f, 48f, -16f)
                reflectiveCurveTo(80f, -1.7f, 80f, 16f)
                curveToRelative(0f, 61.9f, 50.1f, 112f, 112f, 112f)
                reflectiveCurveTo(304f, 77.9f, 304f, 16f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(192f, 192f)
                arcToRelative(128f, 128f, 0f, true, false, 0f, 256f)
                arcToRelative(128f, 128f, 0f, true, false, 0f, -256f)
                close()
            }
        }.build()
        return _Taurus!!
    }

@Suppress("ObjectPropertyName")
private var _Taurus: ImageVector? = null
