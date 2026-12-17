package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Envelope: ImageVector
    get() {
        if (_Envelope != null) {
            return _Envelope!!
        }
        _Envelope = ImageVector.Builder(
            name = "Envelope",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(61.4f, 64f)
                curveTo(27.5f, 64f, 0f, 91.5f, 0f, 125.4f)
                curveTo(0f, 126.3f, 0f, 127.1f, 0.1f, 128f)
                lineTo(0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                lineToRelative(-0.1f, 0f)
                curveToRelative(0f, -0.9f, 0.1f, -1.7f, 0.1f, -2.6f)
                curveToRelative(0f, -33.9f, -27.5f, -61.4f, -61.4f, -61.4f)
                lineTo(61.4f, 64f)
                close()
                moveTo(464f, 192.3f)
                lineTo(464f, 384f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 400f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -191.7f)
                lineToRelative(154.8f, 117.4f)
                curveToRelative(31.4f, 23.9f, 74.9f, 23.9f, 106.4f, 0f)
                lineTo(464f, 192.3f)
                close()
                moveTo(48f, 125.4f)
                curveTo(48f, 118f, 54f, 112f, 61.4f, 112f)
                lineToRelative(389.2f, 0f)
                curveToRelative(7.4f, 0f, 13.4f, 6f, 13.4f, 13.4f)
                curveToRelative(0f, 4.2f, -2f, 8.2f, -5.3f, 10.7f)
                lineTo(280.2f, 271.5f)
                curveToRelative(-14.3f, 10.8f, -34.1f, 10.8f, -48.4f, 0f)
                lineTo(53.3f, 136.1f)
                curveToRelative(-3.3f, -2.5f, -5.3f, -6.5f, -5.3f, -10.7f)
                close()
            }
        }.build()
        return _Envelope!!
    }

@Suppress("ObjectPropertyName")
private var _Envelope: ImageVector? = null
