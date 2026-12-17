package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CaretDown: ImageVector
    get() {
        if (_CaretDown != null) {
            return _CaretDown!!
        }
        _CaretDown = ImageVector.Builder(
            name = "CaretDown",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140.3f, 376.8f)
                curveToRelative(12.6f, 10.2f, 31.1f, 9.5f, 42.8f, -2.2f)
                lineToRelative(128f, -128f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(301.4f, 192f, 288.5f, 192f)
                lineToRelative(-256f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, 7.8f, -29.6f, 19.8f)
                reflectiveCurveTo(0.7f, 237.5f, 9.9f, 246.6f)
                lineToRelative(128f, 128f)
                lineToRelative(2.4f, 2.2f)
                close()
            }
        }.build()
        return _CaretDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDown: ImageVector? = null
