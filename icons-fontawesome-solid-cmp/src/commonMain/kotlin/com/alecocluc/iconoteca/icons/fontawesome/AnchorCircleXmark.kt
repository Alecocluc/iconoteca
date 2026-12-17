package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AnchorCircleXmark: ImageVector
    get() {
        if (_AnchorCircleXmark != null) {
            return _AnchorCircleXmark!!
        }
        _AnchorCircleXmark = ImageVector.Builder(
            name = "AnchorCircleXmark",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320.5f, 96f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                close()
                moveToRelative(-32f, -96f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                curveToRelative(0f, 41.8f, 26.7f, 77.4f, 64f, 90.5f)
                lineToRelative(0f, 257.9f)
                curveToRelative(-62.9f, -14.3f, -110.2f, -69.7f, -111.9f, -136.5f)
                lineToRelative(16.1f, 14.1f)
                curveToRelative(10f, 8.7f, 25.1f, 7.7f, 33.9f, -2.3f)
                reflectiveCurveToRelative(7.7f, -25.1f, -2.3f, -33.9f)
                lineToRelative(-64f, -56f)
                curveToRelative(-9f, -7.9f, -22.6f, -7.9f, -31.6f, 0f)
                lineToRelative(-64f, 56f)
                curveToRelative(-10f, 8.7f, -11f, 23.9f, -2.3f, 33.9f)
                reflectiveCurveToRelative(23.9f, 11f, 33.9f, 2.3f)
                lineToRelative(16.2f, -14.2f)
                curveToRelative(2.1f, 113.1f, 94.4f, 204.1f, 208f, 204.1f)
                curveToRelative(16.6f, 0f, 32.7f, -1.9f, 48.2f, -5.6f)
                curveToRelative(-20.3f, -30.5f, -32.2f, -67f, -32.2f, -106.4f)
                curveToRelative(0f, -27.3f, 5.7f, -53.3f, 16f, -76.9f)
                lineToRelative(0f, -136.6f)
                curveToRelative(37.3f, -13.2f, 64f, -48.7f, 64f, -90.5f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                close()
                moveToRelative(208f, 544f)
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
        return _AnchorCircleXmark!!
    }

@Suppress("ObjectPropertyName")
private var _AnchorCircleXmark: ImageVector? = null
