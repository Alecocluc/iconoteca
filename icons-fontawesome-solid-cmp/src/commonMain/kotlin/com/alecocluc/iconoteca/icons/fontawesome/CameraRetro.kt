package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CameraRetro: ImageVector
    get() {
        if (_CameraRetro != null) {
            return _CameraRetro!!
        }
        _CameraRetro = ImageVector.Builder(
            name = "CameraRetro",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 416f)
                lineToRelative(0f, -208f)
                lineToRelative(136.2f, 0f)
                curveToRelative(13.5f, -20.2f, 32f, -36.8f, 53.7f, -48f)
                lineTo(0f, 160f)
                lineTo(0f, 125.7f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(0.1f, 0f)
                curveTo(65.3f, 45.1f, 79.1f, 32f, 96f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(16.9f, 0f, 30.7f, 13.1f, 31.9f, 29.7f)
                lineToRelative(32.1f, 0f)
                lineToRelative(51.2f, -23.8f)
                curveToRelative(8.4f, -3.9f, 17.6f, -6f, 26.9f, -6f)
                lineTo(448f, 32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 64f)
                lineToRelative(-190f, 0f)
                curveToRelative(21.7f, 11.2f, 40.2f, 27.8f, 53.7f, 48f)
                lineToRelative(136.2f, 0f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                close()
                moveTo(256f, 192f)
                arcToRelative(96.1f, 96.1f, 0f, true, false, 0f, 192.1f)
                arcToRelative(96.1f, 96.1f, 0f, true, false, 0f, -192.1f)
                close()
            }
        }.build()
        return _CameraRetro!!
    }

@Suppress("ObjectPropertyName")
private var _CameraRetro: ImageVector? = null
