package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CameraAlt: ImageVector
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
                moveTo(149.1f, 64.8f)
                lineTo(138.7f, 96f)
                lineTo(64f, 96f)
                curveTo(28.7f, 96f, 0f, 124.7f, 0f, 160f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-74.7f, 0f)
                lineToRelative(-10.4f, -31.2f)
                curveTo(356.4f, 45.2f, 338.1f, 32f, 317.4f, 32f)
                lineTo(194.6f, 32f)
                curveToRelative(-20.7f, 0f, -39f, 13.2f, -45.5f, 32.8f)
                close()
                moveTo(256f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                close()
            }
        }.build()
        return _CameraAlt!!
    }

@Suppress("ObjectPropertyName")
private var _CameraAlt: ImageVector? = null
