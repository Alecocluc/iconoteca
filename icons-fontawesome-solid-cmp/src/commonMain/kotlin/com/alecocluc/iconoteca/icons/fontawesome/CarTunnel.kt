package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CarTunnel: ImageVector
    get() {
        if (_CarTunnel != null) {
            return _CarTunnel!!
        }
        _CarTunnel = ImageVector.Builder(
            name = "CarTunnel",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveTo(114.6f, 0f, 0f, 114.6f, 0f, 256f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(42.8f, 0f)
                curveToRelative(-6.6f, -5.9f, -10.8f, -14.4f, -10.8f, -24f)
                lineToRelative(0f, -113.1f)
                curveToRelative(0f, -13.5f, 3.1f, -26.8f, 9f, -38.9f)
                lineToRelative(39.7f, -80.8f)
                curveToRelative(9.4f, -19.1f, 28.9f, -31.3f, 50.2f, -31.3f)
                lineTo(317f, 224f)
                curveToRelative(21.3f, 0f, 40.8f, 12.1f, 50.2f, 31.3f)
                lineTo(407f, 336f)
                curveToRelative(5.9f, 12.1f, 9f, 25.4f, 9f, 38.9f)
                lineTo(416f, 488f)
                curveToRelative(0f, 9.6f, -4.2f, 18.1f, -10.8f, 24f)
                lineToRelative(42.8f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -192f)
                curveTo(512f, 114.6f, 397.4f, 0f, 256f, 0f)
                close()
                moveTo(362.8f, 512f)
                curveToRelative(-6.6f, -5.9f, -10.8f, -14.4f, -10.8f, -24f)
                lineToRelative(0f, -24f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 9.6f, -4.2f, 18.1f, -10.8f, 24f)
                lineToRelative(213.7f, 0f)
                close()
                moveToRelative(-175f, -235.5f)
                lineToRelative(-29.3f, 59.5f)
                lineToRelative(194.9f, 0f)
                lineToRelative(-29.3f, -59.5f)
                curveToRelative(-1.3f, -2.7f, -4.1f, -4.5f, -7.2f, -4.5f)
                lineTo(195f, 272f)
                curveToRelative(-3f, 0f, -5.8f, 1.7f, -7.2f, 4.5f)
                close()
                moveTo(176f, 424f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(184f, -24f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _CarTunnel!!
    }

@Suppress("ObjectPropertyName")
private var _CarTunnel: ImageVector? = null
