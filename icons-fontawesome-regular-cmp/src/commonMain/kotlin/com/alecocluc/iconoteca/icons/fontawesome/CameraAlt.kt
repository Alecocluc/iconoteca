package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CameraAlt: ImageVector
    get() {
        if (_CameraAlt != null) {
            return _CameraAlt!!
        }
        _CameraAlt = ImageVector.Builder(
            name = "CameraAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(193.1f, 32f)
                curveToRelative(-18.7f, 0f, -36.2f, 9.4f, -46.6f, 24.9f)
                lineTo(120.5f, 96f)
                lineTo(64f, 96f)
                curveTo(28.7f, 96f, 0f, 124.7f, 0f, 160f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-56.5f, 0f)
                lineToRelative(-26f, -39.1f)
                curveTo(355.1f, 41.4f, 337.6f, 32f, 318.9f, 32f)
                lineTo(193.1f, 32f)
                close()
                moveToRelative(-6.7f, 51.6f)
                curveToRelative(1.5f, -2.2f, 4f, -3.6f, 6.7f, -3.6f)
                lineToRelative(125.7f, 0f)
                curveToRelative(2.7f, 0f, 5.2f, 1.3f, 6.7f, 3.6f)
                lineToRelative(33.2f, 49.8f)
                curveToRelative(4.5f, 6.7f, 11.9f, 10.7f, 20f, 10.7f)
                lineToRelative(69.3f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 432f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(69.3f, 0f)
                curveToRelative(8f, 0f, 15.5f, -4f, 20f, -10.7f)
                lineToRelative(33.2f, -49.8f)
                close()
                moveTo(256f, 384f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, -224f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, 224f)
                close()
                moveTo(192f, 272f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, -128f, 0f)
                close()
            }
        }.build()
        return _CameraAlt!!
    }

@Suppress("ObjectPropertyName")
private var _CameraAlt: ImageVector? = null
