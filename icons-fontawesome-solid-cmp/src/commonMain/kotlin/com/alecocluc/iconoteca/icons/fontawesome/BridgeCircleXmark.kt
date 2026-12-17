package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BridgeCircleXmark: ImageVector
    get() {
        if (_BridgeCircleXmark != null) {
            return _BridgeCircleXmark!!
        }
        _BridgeCircleXmark = ImageVector.Builder(
            name = "BridgeCircleXmark",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                reflectiveCurveTo(14.3f, 96f, 32f, 96f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(37.6f, 9.4f, 64f, 43.2f, 64f, 82f)
                lineToRelative(0f, 94f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                curveToRelative(6.4f, 0f, 12.7f, 0.6f, 18.7f, 1.8f)
                curveToRelative(34.7f, -49.5f, 92.2f, -81.8f, 157.3f, -81.8f)
                curveToRelative(28.6f, 0f, 55.6f, 6.2f, 80f, 17.4f)
                lineToRelative(0f, -65.4f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(8f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 32f)
                close()
                moveTo(424f, 96f)
                lineToRelative(0f, 64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(80f, 0f)
                close()
                moveTo(296f, 96f)
                lineToRelative(0f, 64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(80f, 0f)
                close()
                moveTo(88f, 96f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveTo(432f, 544f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, -288f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, 288f)
                close()
                moveToRelative(59.3f, -180.7f)
                lineToRelative(-36.7f, 36.7f)
                lineToRelative(36.7f, 36.7f)
                curveToRelative(6.2f, 6.2f, 6.2f, 16.4f, 0f, 22.6f)
                reflectiveCurveToRelative(-16.4f, 6.2f, -22.6f, 0f)
                lineToRelative(-36.7f, -36.7f)
                lineToRelative(-36.7f, 36.7f)
                curveToRelative(-6.2f, 6.2f, -16.4f, 6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, -16.4f, 0f, -22.6f)
                lineToRelative(36.7f, -36.7f)
                lineToRelative(-36.7f, -36.7f)
                curveToRelative(-6.2f, -6.2f, -6.2f, -16.4f, 0f, -22.6f)
                reflectiveCurveToRelative(16.4f, -6.2f, 22.6f, 0f)
                lineToRelative(36.7f, 36.7f)
                lineToRelative(36.7f, -36.7f)
                curveToRelative(6.2f, -6.2f, 16.4f, -6.2f, 22.6f, 0f)
                reflectiveCurveToRelative(6.2f, 16.4f, 0f, 22.6f)
                close()
            }
        }.build()
        return _BridgeCircleXmark!!
    }

@Suppress("ObjectPropertyName")
private var _BridgeCircleXmark: ImageVector? = null
