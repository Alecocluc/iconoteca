package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Brush: ImageVector
    get() {
        if (_Brush != null) {
            return _Brush!!
        }
        _Brush = ImageVector.Builder(
            name = "Brush",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.4f, 6f)
                curveToRelative(-1.5f, -3.6f, -5f, -6f, -8.9f, -6f)
                lineToRelative(-19f, 0f)
                curveToRelative(-3.9f, 0f, -7.5f, 2.4f, -8.9f, 6f)
                lineTo(104.9f, 57.7f)
                curveToRelative(-3.2f, 8f, -14.6f, 8f, -17.8f, 0f)
                lineTo(66.4f, 6f)
                curveToRelative(-1.5f, -3.6f, -5f, -6f, -8.9f, -6f)
                lineTo(48f, 0f)
                curveTo(21.5f, 0f, 0f, 21.5f, 0f, 48f)
                lineToRelative(0f, 208f)
                lineToRelative(384f, 0f)
                lineToRelative(0f, -208f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(230.5f, 0f)
                curveToRelative(-3.9f, 0f, -7.5f, 2.4f, -8.9f, 6f)
                lineTo(200.9f, 57.7f)
                curveToRelative(-3.2f, 8f, -14.6f, 8f, -17.8f, 0f)
                lineTo(162.4f, 6f)
                close()
                moveTo(0f, 304f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                reflectiveCurveToRelative(64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -16f)
                lineToRelative(-384f, 0f)
                close()
                moveTo(192f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                close()
            }
        }.build()
        return _Brush!!
    }

@Suppress("ObjectPropertyName")
private var _Brush: ImageVector? = null
