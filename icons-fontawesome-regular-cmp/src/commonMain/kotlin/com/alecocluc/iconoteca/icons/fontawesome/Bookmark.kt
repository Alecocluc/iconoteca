package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Bookmark: ImageVector
    get() {
        if (_Bookmark != null) {
            return _Bookmark!!
        }
        _Bookmark = ImageVector.Builder(
            name = "Bookmark",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 417.1f)
                curveToRelative(0f, 25.6f, -28.5f, 40.8f, -49.8f, 26.6f)
                lineTo(192f, 412.8f)
                lineTo(49.8f, 507.7f)
                curveTo(28.5f, 521.9f, 0f, 506.6f, 0f, 481.1f)
                lineTo(0f, 64f)
                close()
                moveTo(64f, 48f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 387.2f)
                lineToRelative(117.4f, -78.2f)
                curveToRelative(16.1f, -10.7f, 37.1f, -10.7f, 53.2f, 0f)
                lineTo(336f, 451.2f)
                lineTo(336f, 64f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(64f, 48f)
                close()
            }
        }.build()
        return _Bookmark!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark: ImageVector? = null
