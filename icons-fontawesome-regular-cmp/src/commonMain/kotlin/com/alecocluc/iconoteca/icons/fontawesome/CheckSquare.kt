package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CheckSquare: ImageVector
    get() {
        if (_CheckSquare != null) {
            return _CheckSquare!!
        }
        _CheckSquare = ImageVector.Builder(
            name = "CheckSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                close()
                moveTo(64f, 80f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(320f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(64f, 80f)
                close()
                moveToRelative(230.7f, 89.9f)
                curveToRelative(7.8f, -10.7f, 22.8f, -13.1f, 33.5f, -5.3f)
                curveToRelative(10.7f, 7.8f, 13.1f, 22.8f, 5.3f, 33.5f)
                lineTo(211.4f, 366.1f)
                curveToRelative(-4.1f, 5.7f, -10.5f, 9.3f, -17.5f, 9.8f)
                curveToRelative(-7f, 0.5f, -13.9f, -2f, -18.8f, -6.9f)
                lineToRelative(-55.9f, -55.9f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(36f, 36f)
                lineToRelative(105.6f, -145.2f)
                close()
            }
        }.build()
        return _CheckSquare!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSquare: ImageVector? = null
