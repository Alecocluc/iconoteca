package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UpDownLeftRight: ImageVector
    get() {
        if (_UpDownLeftRight != null) {
            return _UpDownLeftRight!!
        }
        _UpDownLeftRight = ImageVector.Builder(
            name = "UpDownLeftRight",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(278.6f, 9.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-64f, 64f)
                curveToRelative(-9.2f, 9.2f, -11.9f, 22.9f, -6.9f, 34.9f)
                reflectiveCurveTo(179.1f, 128f, 192f, 128f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -12.9f, -7.8f, -24.6f, -19.8f, -29.6f)
                reflectiveCurveToRelative(-25.7f, -2.2f, -34.9f, 6.9f)
                lineToRelative(-64f, 64f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(64f, 64f)
                curveToRelative(9.2f, 9.2f, 22.9f, 11.9f, 34.9f, 6.9f)
                reflectiveCurveTo(128f, 332.9f, 128f, 320f)
                lineToRelative(0f, -32f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-32f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, 7.8f, -29.6f, 19.8f)
                reflectiveCurveToRelative(-2.2f, 25.7f, 6.9f, 34.9f)
                lineToRelative(64f, 64f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(64f, -64f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(332.9f, 384f, 320f, 384f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 12.9f, 7.8f, 24.6f, 19.8f, 29.6f)
                reflectiveCurveToRelative(25.7f, 2.2f, 34.9f, -6.9f)
                lineToRelative(64f, -64f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-64f, -64f)
                curveToRelative(-9.2f, -9.2f, -22.9f, -11.9f, -34.9f, -6.9f)
                reflectiveCurveTo(384f, 179.1f, 384f, 192f)
                lineToRelative(0f, 32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(32f, 0f)
                curveToRelative(12.9f, 0f, 24.6f, -7.8f, 29.6f, -19.8f)
                reflectiveCurveToRelative(2.2f, -25.7f, -6.9f, -34.9f)
                lineToRelative(-64f, -64f)
                close()
            }
        }.build()
        return _UpDownLeftRight!!
    }

@Suppress("ObjectPropertyName")
private var _UpDownLeftRight: ImageVector? = null
