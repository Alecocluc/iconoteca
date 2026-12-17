package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BoltLightning: ImageVector
    get() {
        if (_BoltLightning != null) {
            return _BoltLightning!!
        }
        _BoltLightning = ImageVector.Builder(
            name = "BoltLightning",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                lineTo(28.5f, 28f)
                curveToRelative(2f, -16f, 15.6f, -28f, 31.8f, -28f)
                lineTo(228.9f, 0f)
                curveToRelative(15f, 0f, 27.1f, 12.1f, 27.1f, 27.1f)
                curveToRelative(0f, 3.2f, -0.6f, 6.5f, -1.7f, 9.5f)
                lineTo(208f, 160f)
                lineTo(347.3f, 160f)
                curveToRelative(20.2f, 0f, 36.7f, 16.4f, 36.7f, 36.7f)
                curveToRelative(0f, 7.4f, -2.2f, 14.6f, -6.4f, 20.7f)
                lineToRelative(-192.2f, 281f)
                curveToRelative(-5.9f, 8.6f, -15.6f, 13.7f, -25.9f, 13.7f)
                lineToRelative(-2.9f, 0f)
                curveToRelative(-15.7f, 0f, -28.5f, -12.8f, -28.5f, -28.5f)
                curveToRelative(0f, -2.3f, 0.3f, -4.6f, 0.9f, -6.9f)
                lineTo(176f, 288f)
                lineTo(32f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _BoltLightning!!
    }

@Suppress("ObjectPropertyName")
private var _BoltLightning: ImageVector? = null
