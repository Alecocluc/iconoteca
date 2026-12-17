package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandPointLeft: ImageVector
    get() {
        if (_HandPointLeft != null) {
            return _HandPointLeft!!
        }
        _HandPointLeft = ImageVector.Builder(
            name = "HandPointLeft",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 110.3f, 0f, 128f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(208f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-208f, 0f)
                close()
                moveTo(192f, 288f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                close()
                moveToRelative(-64f, -64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(48f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-48f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveToRelative(96f, 160f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                close()
                moveToRelative(88f, -96f)
                lineToRelative(-0.6f, 0f)
                curveToRelative(5.4f, 9.4f, 8.6f, 20.3f, 8.6f, 32f)
                curveToRelative(0f, 13.2f, -4f, 25.4f, -10.8f, 35.6f)
                curveToRelative(24.9f, 8.7f, 42.8f, 32.5f, 42.8f, 60.4f)
                curveToRelative(0f, 11.7f, -3.1f, 22.6f, -8.6f, 32f)
                lineToRelative(8.6f, 0f)
                curveToRelative(88.4f, 0f, 160f, -71.6f, 160f, -160f)
                lineToRelative(0f, -61.7f)
                curveToRelative(0f, -42.4f, -16.9f, -83.1f, -46.9f, -113.1f)
                lineToRelative(-11.6f, -11.6f)
                curveTo(429.5f, 77.5f, 396.9f, 64f, 363f, 64f)
                lineToRelative(-27f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                reflectiveCurveToRelative(40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -56f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 56f)
                curveToRelative(0f, 39.8f, -32.2f, 72f, -72f, 72f)
                close()
            }
        }.build()
        return _HandPointLeft!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointLeft: ImageVector? = null
