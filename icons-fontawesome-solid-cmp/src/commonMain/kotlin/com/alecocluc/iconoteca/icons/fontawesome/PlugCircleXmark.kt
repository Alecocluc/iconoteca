package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlugCircleXmark: ImageVector
    get() {
        if (_PlugCircleXmark != null) {
            return _PlugCircleXmark!!
        }
        _PlugCircleXmark = ImageVector.Builder(
            name = "PlugCircleXmark",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, -32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 48.7f)
                curveToRelative(-98.6f, 8.1f, -176f, 90.7f, -176f, 191.3f)
                curveToRelative(0f, 27.3f, 5.7f, 53.3f, 16f, 76.9f)
                lineToRelative(0f, 3.1f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -66.7f)
                curveTo(165.2f, 398.1f, 96f, 319.1f, 96f, 224f)
                lineToRelative(0f, -64f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(78.3f, 96f, 96f, 96f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(496f, 256f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, 288f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, -288f)
                close()
                moveToRelative(59.3f, 107.3f)
                curveToRelative(6.2f, -6.2f, 6.2f, -16.4f, 0f, -22.6f)
                reflectiveCurveToRelative(-16.4f, -6.2f, -22.6f, 0f)
                lineToRelative(-36.7f, 36.7f)
                lineToRelative(-36.7f, -36.7f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(36.7f, 36.7f)
                lineToRelative(-36.7f, 36.7f)
                curveToRelative(-6.2f, 6.2f, -6.2f, 16.4f, 0f, 22.6f)
                reflectiveCurveToRelative(16.4f, 6.2f, 22.6f, 0f)
                lineToRelative(36.7f, -36.7f)
                lineToRelative(36.7f, 36.7f)
                curveToRelative(6.2f, 6.2f, 16.4f, 6.2f, 22.6f, 0f)
                reflectiveCurveToRelative(6.2f, -16.4f, 0f, -22.6f)
                lineToRelative(-36.7f, -36.7f)
                lineToRelative(36.7f, -36.7f)
                close()
            }
        }.build()
        return _PlugCircleXmark!!
    }

@Suppress("ObjectPropertyName")
private var _PlugCircleXmark: ImageVector? = null
