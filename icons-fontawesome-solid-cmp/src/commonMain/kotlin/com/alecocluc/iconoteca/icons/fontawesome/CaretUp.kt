package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CaretUp: ImageVector
    get() {
        if (_CaretUp != null) {
            return _CaretUp!!
        }
        _CaretUp = ImageVector.Builder(
            name = "CaretUp",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140.3f, 135.2f)
                curveToRelative(12.6f, -10.3f, 31.1f, -9.5f, 42.8f, 2.2f)
                lineToRelative(128f, 128f)
                curveToRelative(9.2f, 9.2f, 11.9f, 22.9f, 6.9f, 34.9f)
                reflectiveCurveTo(301.4f, 320f, 288.5f, 320f)
                lineToRelative(-256f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, -7.8f, -29.6f, -19.8f)
                reflectiveCurveTo(0.7f, 274.5f, 9.9f, 265.4f)
                lineToRelative(128f, -128f)
                lineToRelative(2.4f, -2.2f)
                close()
            }
        }.build()
        return _CaretUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUp: ImageVector? = null
