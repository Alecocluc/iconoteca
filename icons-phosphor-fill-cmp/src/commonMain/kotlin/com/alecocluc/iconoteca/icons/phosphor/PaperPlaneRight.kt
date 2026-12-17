package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PaperPlaneRight: ImageVector
    get() {
        if (_PaperPlaneRight != null) {
            return _PaperPlaneRight!!
        }
        _PaperPlaneRight = ImageVector.Builder(
            name = "PaperPlaneRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 127.89f)
                arcToRelative(16f, 16f, 0f, false, true, -8.18f, 14f)
                lineTo(55.91f, 237.9f)
                arcTo(16.14f, 16.14f, 0f, false, true, 48f, 240f)
                arcToRelative(16f, 16f, 0f, false, true, -15.05f, -21.34f)
                lineTo(60.3f, 138.71f)
                arcTo(4f, 4f, 0f, false, true, 64.09f, 136f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8.53f)
                arcToRelative(8.19f, 8.19f, 0f, false, false, -8.26f, -7.47f)
                horizontalLineTo(64.16f)
                arcToRelative(4f, 4f, 0f, false, true, -3.79f, -2.7f)
                lineToRelative(-27.44f, -80f)
                arcTo(16f, 16f, 0f, false, true, 55.85f, 18.07f)
                lineToRelative(168f, 95.89f)
                arcTo(16f, 16f, 0f, false, true, 232f, 127.89f)
                close()
            }
        }.build()
        return _PaperPlaneRight!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneRight: ImageVector? = null
