package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.TumblrSquare: ImageVector
    get() {
        if (_TumblrSquare != null) {
            return _TumblrSquare!!
        }
        _TumblrSquare = ImageVector.Builder(
            name = "TumblrSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                close()
                moveTo(256.8f, 416f)
                curveToRelative(-75.5f, 0f, -91.9f, -55.5f, -91.9f, -87.9f)
                lineToRelative(0f, -90f)
                lineToRelative(-29.7f, 0f)
                curveToRelative(-3.4f, 0f, -6.2f, -2.8f, -6.2f, -6.2f)
                lineToRelative(0f, -42.5f)
                curveToRelative(0f, -4.5f, 2.8f, -8.5f, 7.1f, -10f)
                curveToRelative(38.8f, -13.7f, 50.9f, -47.5f, 52.7f, -73.2f)
                curveToRelative(0.5f, -6.9f, 4.1f, -10.2f, 10f, -10.2f)
                lineToRelative(44.3f, 0f)
                curveToRelative(3.4f, 0f, 6.2f, 2.8f, 6.2f, 6.2f)
                lineToRelative(0f, 72f)
                lineToRelative(51.9f, 0f)
                curveToRelative(3.4f, 0f, 6.2f, 2.8f, 6.2f, 6.2f)
                lineToRelative(0f, 51.1f)
                curveToRelative(0f, 3.4f, -2.8f, 6.2f, -6.2f, 6.2f)
                lineToRelative(-52.1f, 0f)
                lineToRelative(0f, 83.3f)
                curveToRelative(0f, 21.4f, 14.8f, 33.5f, 42.5f, 22.4f)
                curveToRelative(3f, -1.2f, 5.6f, -2f, 8f, -1.4f)
                curveToRelative(2.2f, 0.5f, 3.6f, 2.1f, 4.6f, 4.9f)
                lineTo(318f, 387.1f)
                curveToRelative(1f, 3.2f, 2f, 6.7f, -0.3f, 9.1f)
                curveToRelative(-8.5f, 9.1f, -31.2f, 19.8f, -60.9f, 19.8f)
                close()
            }
        }.build()
        return _TumblrSquare!!
    }

@Suppress("ObjectPropertyName")
private var _TumblrSquare: ImageVector? = null
