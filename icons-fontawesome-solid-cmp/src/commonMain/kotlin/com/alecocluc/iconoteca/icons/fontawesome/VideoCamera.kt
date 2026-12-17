package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VideoCamera: ImageVector
    get() {
        if (_VideoCamera != null) {
            return _VideoCamera!!
        }
        _VideoCamera = ImageVector.Builder(
            name = "VideoCamera",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 64f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(96f, 64f)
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
        return _VideoCamera!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCamera: ImageVector? = null
