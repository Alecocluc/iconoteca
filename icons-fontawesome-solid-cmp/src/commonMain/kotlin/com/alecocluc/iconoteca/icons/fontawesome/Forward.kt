package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Forward: ImageVector
    get() {
        if (_Forward != null) {
            return _Forward!!
        }
        _Forward = ImageVector.Builder(
            name = "Forward",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(371.7f, 43.1f)
                curveTo(360.1f, 32f, 343f, 28.9f, 328.3f, 35.2f)
                reflectiveCurveTo(304f, 56f, 304f, 72f)
                lineToRelative(0f, 136.3f)
                lineToRelative(-172.3f, -165.1f)
                curveTo(120.1f, 32f, 103f, 28.9f, 88.3f, 35.2f)
                reflectiveCurveTo(64f, 56f, 64f, 72f)
                lineToRelative(0f, 368f)
                curveToRelative(0f, 16f, 9.6f, 30.5f, 24.3f, 36.8f)
                reflectiveCurveToRelative(31.8f, 3.2f, 43.4f, -7.9f)
                lineTo(304f, 303.7f)
                lineTo(304f, 440f)
                curveToRelative(0f, 16f, 9.6f, 30.5f, 24.3f, 36.8f)
                reflectiveCurveToRelative(31.8f, 3.2f, 43.4f, -7.9f)
                lineToRelative(192f, -184f)
                curveToRelative(7.9f, -7.5f, 12.3f, -18f, 12.3f, -28.9f)
                reflectiveCurveToRelative(-4.5f, -21.3f, -12.3f, -28.9f)
                lineToRelative(-192f, -184f)
                close()
            }
        }.build()
        return _Forward!!
    }

@Suppress("ObjectPropertyName")
private var _Forward: ImageVector? = null
