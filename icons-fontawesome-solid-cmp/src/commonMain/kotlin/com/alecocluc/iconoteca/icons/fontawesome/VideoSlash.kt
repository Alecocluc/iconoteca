package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VideoSlash: ImageVector
    get() {
        if (_VideoSlash != null) {
            return _VideoSlash!!
        }
        _VideoSlash = ImageVector.Builder(
            name = "VideoSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-153f, -153f)
                lineToRelative(0f, -222.2f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(129.8f, 64f)
                lineTo(41f, -24.9f)
                close()
                moveTo(32f, 128f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(7.8f, 0f, 15.3f, -1.4f, 22.2f, -4f)
                lineTo(36f, 105.8f)
                curveToRelative(-2.6f, 6.9f, -4f, 14.4f, -4f, 22.2f)
                close()
                moveTo(464f, 336f)
                lineToRelative(73.5f, 58.8f)
                curveToRelative(4.2f, 3.4f, 9.4f, 5.2f, 14.8f, 5.2f)
                curveToRelative(13.1f, 0f, 23.7f, -10.6f, 23.7f, -23.7f)
                lineToRelative(0f, -240.6f)
                curveToRelative(0f, -13.1f, -10.6f, -23.7f, -23.7f, -23.7f)
                curveToRelative(-5.4f, 0f, -10.6f, 1.8f, -14.8f, 5.2f)
                lineTo(464f, 176f)
                lineTo(464f, 336f)
                close()
            }
        }.build()
        return _VideoSlash!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSlash: ImageVector? = null
