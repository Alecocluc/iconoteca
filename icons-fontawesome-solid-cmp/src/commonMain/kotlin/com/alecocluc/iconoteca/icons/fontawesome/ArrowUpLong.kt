package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowUpLong: ImageVector
    get() {
        if (_ArrowUpLong != null) {
            return _ArrowUpLong!!
        }
        _ArrowUpLong = ImageVector.Builder(
            name = "ArrowUpLong",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182.6f, -22.6f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-128f, 128f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineTo(128f, 77.3f)
                lineTo(128f, 512f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -434.7f)
                lineToRelative(73.4f, 73.4f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-128f, -128f)
                close()
            }
        }.build()
        return _ArrowUpLong!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpLong: ImageVector? = null
