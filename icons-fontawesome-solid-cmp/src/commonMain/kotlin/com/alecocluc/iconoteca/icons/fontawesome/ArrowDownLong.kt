package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowDownLong: ImageVector
    get() {
        if (_ArrowDownLong != null) {
            return _ArrowDownLong!!
        }
        _ArrowDownLong = ImageVector.Builder(
            name = "ArrowDownLong",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(137.4f, 534.6f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(128f, -128f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineTo(192f, 434.7f)
                lineTo(192f, 0f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(128f, -17.7f, 128f, 0f)
                lineToRelative(0f, 434.7f)
                lineToRelative(-73.4f, -73.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(128f, 128f)
                close()
            }
        }.build()
        return _ArrowDownLong!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLong: ImageVector? = null
