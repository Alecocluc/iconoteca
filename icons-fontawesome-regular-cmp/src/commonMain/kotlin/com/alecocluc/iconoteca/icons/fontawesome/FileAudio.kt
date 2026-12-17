package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FileAudio: ImageVector
    get() {
        if (_FileAudio != null) {
            return _FileAudio!!
        }
        _FileAudio = ImageVector.Builder(
            name = "FileAudio",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 48f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 39.8f, 32.2f, 72f, 72f, 72f)
                lineToRelative(88f, 0f)
                lineToRelative(0f, 240f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineTo(48f, 64f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveTo(224f, 67.9f)
                lineToRelative(92.1f, 92.1f)
                lineToRelative(-68.1f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -68.1f)
                close()
                moveTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -261.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(242.7f, 18.7f)
                curveTo(230.7f, 6.7f, 214.5f, 0f, 197.5f, 0f)
                lineTo(64f, 0f)
                close()
                moveTo(221.9f, 267.6f)
                curveToRelative(-4.7f, 10f, -0.3f, 21.9f, 9.7f, 26.6f)
                curveToRelative(19.2f, 8.9f, 32.4f, 28.3f, 32.4f, 50.8f)
                reflectiveCurveToRelative(-13.2f, 41.9f, -32.4f, 50.8f)
                curveToRelative(-10f, 4.7f, -14.4f, 16.6f, -9.7f, 26.6f)
                reflectiveCurveToRelative(16.6f, 14.4f, 26.6f, 9.7f)
                curveTo(281.2f, 416.8f, 304f, 383.6f, 304f, 345f)
                reflectiveCurveToRelative(-22.8f, -71.9f, -55.6f, -87.1f)
                curveToRelative(-10f, -4.7f, -21.9f, -0.3f, -26.6f, 9.7f)
                close()
                moveTo(104f, 305f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(16f, 0f)
                lineToRelative(27.2f, 34f)
                curveToRelative(3f, 3.8f, 7.6f, 6f, 12.5f, 6f)
                lineToRelative(0.3f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-0.3f, 0f)
                curveToRelative(-4.9f, 0f, -9.5f, 2.2f, -12.5f, 6f)
                lineToRelative(-27.2f, 34f)
                lineToRelative(-16f, 0f)
                close()
                moveTo(223.3f, 373f)
                curveToRelative(9.9f, -5.4f, 16.7f, -16f, 16.7f, -28.1f)
                reflectiveCurveToRelative(-6.7f, -22.7f, -16.7f, -28.1f)
                curveToRelative(-7.8f, -4.2f, -15.3f, 3.3f, -15.3f, 12.1f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, 7.6f, 16.3f, 15.3f, 12.1f)
                close()
            }
        }.build()
        return _FileAudio!!
    }

@Suppress("ObjectPropertyName")
private var _FileAudio: ImageVector? = null
