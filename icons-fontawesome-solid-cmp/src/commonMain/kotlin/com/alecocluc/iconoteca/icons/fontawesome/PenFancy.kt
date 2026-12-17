package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PenFancy: ImageVector
    get() {
        if (_PenFancy != null) {
            return _PenFancy!!
        }
        _PenFancy = ImageVector.Builder(
            name = "PenFancy",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373.5f, 27.1f)
                curveToRelative(15f, -17.2f, 36.7f, -27.1f, 59.6f, -27.1f)
                curveToRelative(43.6f, 0f, 79f, 35.4f, 79f, 79f)
                curveToRelative(0f, 22.8f, -9.9f, 44.6f, -27.1f, 59.6f)
                lineTo(283.7f, 313.8f)
                lineTo(273f, 303f)
                lineTo(209f, 239f)
                lineTo(198.2f, 228.3f)
                lineTo(373.5f, 27.1f)
                close()
                moveTo(161.1f, 259f)
                curveTo(162f, 260f, 188f, 286f, 239f, 337f)
                lineToRelative(13.9f, 13.9f)
                lineToRelative(-17.1f, 74.2f)
                curveToRelative(-3.9f, 17.1f, -16.9f, 30.7f, -33.8f, 35.4f)
                lineToRelative(-169.8f, 47.5f)
                lineToRelative(92.3f, -92.3f)
                curveToRelative(1.2f, 0.1f, 2.3f, 0.2f, 3.5f, 0.2f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                curveToRelative(0f, 1.2f, 0.1f, 2.4f, 0.2f, 3.5f)
                lineTo(3.9f, 479.8f)
                lineTo(51.5f, 310f)
                curveToRelative(4.7f, -16.9f, 18.3f, -29.9f, 35.4f, -33.8f)
                lineTo(161.1f, 259f)
                close()
            }
        }.build()
        return _PenFancy!!
    }

@Suppress("ObjectPropertyName")
private var _PenFancy: ImageVector? = null
