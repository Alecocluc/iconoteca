package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.RectangleTimes: ImageVector
    get() {
        if (_RectangleTimes != null) {
            return _RectangleTimes!!
        }
        _RectangleTimes = ImageVector.Builder(
            name = "RectangleTimes",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 112f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(384f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(64f, 112f)
                close()
                moveTo(0f, 128f)
                curveTo(0f, 92.7f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 128f)
                close()
                moveToRelative(334.1f, 49.9f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-44.1f, 44.1f)
                lineToRelative(44.1f, 44.1f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-44.1f, -44.1f)
                lineToRelative(-44.1f, 44.1f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(44.1f, -44.1f)
                lineToRelative(-44.1f, -44.1f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(44.1f, 44.1f)
                lineToRelative(44.1f, -44.1f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                close()
            }
        }.build()
        return _RectangleTimes!!
    }

@Suppress("ObjectPropertyName")
private var _RectangleTimes: ImageVector? = null
