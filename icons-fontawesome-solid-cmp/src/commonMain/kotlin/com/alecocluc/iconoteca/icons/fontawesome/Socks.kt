package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Socks: ImageVector
    get() {
        if (_Socks != null) {
            return _Socks!!
        }
        _Socks = ImageVector.Builder(
            name = "Socks",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252.8f, 0f)
                lineTo(176f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 16f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -17.5f, 4.7f, -33.9f, 12.8f, -48f)
                close()
                moveTo(128f, 112f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 20.1f, -9.5f, 39.1f, -25.6f, 51.2f)
                lineToRelative(-64f, 48f)
                curveToRelative(-24.2f, 18.1f, -38.4f, 46.6f, -38.4f, 76.8f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                curveToRelative(15.4f, 0f, 30.5f, -3.7f, 44f, -10.7f)
                curveToRelative(-17.6f, -23.9f, -28f, -53.4f, -28f, -85.3f)
                curveToRelative(0f, -45.3f, 21.3f, -88f, 57.6f, -115.2f)
                lineToRelative(64f, -48f)
                curveToRelative(4f, -3f, 6.4f, -7.8f, 6.4f, -12.8f)
                lineToRelative(0f, -128f)
                lineToRelative(-112f, 0f)
                close()
                moveToRelative(160f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 20.1f, -9.5f, 39.1f, -25.6f, 51.2f)
                lineToRelative(-64f, 48f)
                curveToRelative(-24.2f, 18.1f, -38.4f, 46.6f, -38.4f, 76.8f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                curveToRelative(20.8f, 0f, 41f, -6.7f, 57.6f, -19.2f)
                lineToRelative(115.2f, -86.4f)
                curveTo(461f, 382.2f, 480f, 344.3f, 480f, 304f)
                lineToRelative(0f, -192f)
                lineToRelative(-192f, 0f)
                close()
                moveTo(480f, 64f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(336f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 16f)
                lineToRelative(192f, 0f)
                close()
            }
        }.build()
        return _Socks!!
    }

@Suppress("ObjectPropertyName")
private var _Socks: ImageVector? = null
