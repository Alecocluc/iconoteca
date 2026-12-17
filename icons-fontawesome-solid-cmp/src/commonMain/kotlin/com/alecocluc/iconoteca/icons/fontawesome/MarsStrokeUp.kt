package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MarsStrokeUp: ImageVector
    get() {
        if (_MarsStrokeUp != null) {
            return _MarsStrokeUp!!
        }
        _MarsStrokeUp = ImageVector.Builder(
            name = "MarsStrokeUp",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 256f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, 224f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, -224f)
                close()
                moveTo(16f, 368f)
                curveToRelative(0f, -86.3f, 62.1f, -158.1f, 144.1f, -173.1f)
                curveToRelative(-0.1f, -0.9f, -0.1f, -1.9f, -0.1f, -2.9f)
                lineToRelative(0f, -16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -61.4f)
                lineToRelative(-28f, 22.4f)
                curveToRelative(-13.8f, 11f, -33.9f, 8.8f, -45f, -5f)
                reflectiveCurveToRelative(-8.8f, -33.9f, 5f, -45f)
                lineToRelative(80f, -64f)
                curveToRelative(11.7f, -9.3f, 28.3f, -9.3f, 40f, 0f)
                lineToRelative(80f, 64f)
                curveToRelative(13.8f, 11f, 16f, 31.2f, 5f, 45f)
                reflectiveCurveToRelative(-31.2f, 16f, -45f, 5f)
                lineToRelative(-28f, -22.4f)
                lineToRelative(0f, 61.4f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 1f, 0f, 1.9f, -0.1f, 2.9f)
                curveToRelative(82f, 15f, 144.1f, 86.8f, 144.1f, 173.1f)
                curveToRelative(0f, 97.2f, -78.8f, 176f, -176f, 176f)
                reflectiveCurveTo(16f, 465.2f, 16f, 368f)
                close()
            }
        }.build()
        return _MarsStrokeUp!!
    }

@Suppress("ObjectPropertyName")
private var _MarsStrokeUp: ImageVector? = null
