package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CommentNodes: ImageVector
    get() {
        if (_CommentNodes != null) {
            return _CommentNodes!!
        }
        _CommentNodes = ImageVector.Builder(
            name = "CommentNodes",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 208f)
                curveTo(503.7f, 208f, 525.6f, 215.3f, 543.7f, 227.9f)
                curveTo(536.9f, 100.9f, 425f, 0f, 288f, 0f)
                curveTo(146.6f, 0f, 32f, 107.5f, 32f, 240f)
                curveTo(32f, 294.3f, 51.2f, 344.3f, 83.6f, 384.5f)
                lineTo(34.8f, 476.8f)
                curveToRelative(-4.8f, 9f, -3.3f, 20f, 3.6f, 27.5f)
                reflectiveCurveToRelative(17.8f, 9.8f, 27.1f, 5.8f)
                lineToRelative(118.4f, -50.7f)
                curveToRelative(27.2f, 11.4f, 56.9f, 18.4f, 88.1f, 20.2f)
                curveToRelative(0.1f, -18.9f, 4.9f, -38f, 15f, -55.5f)
                curveToRelative(17.1f, -29.7f, 45.8f, -48.5f, 77f, -54.2f)
                lineToRelative(9.2f, -16f)
                curveToRelative(-3.4f, -10.7f, -5.2f, -22f, -5.2f, -33.8f)
                curveToRelative(0f, -61.9f, 50.1f, -112f, 112f, -112f)
                close()
                moveTo(328.6f, 448f)
                curveToRelative(-17.7f, 30.6f, -7.2f, 69.7f, 23.4f, 87.4f)
                reflectiveCurveToRelative(69.7f, 7.2f, 87.4f, -23.4f)
                curveToRelative(1.5f, -2.6f, 2.8f, -5.3f, 3.9f, -8f)
                lineToRelative(73.3f, 0f)
                curveToRelative(1.1f, 2.7f, 2.4f, 5.4f, 3.9f, 8f)
                curveToRelative(17.7f, 30.6f, 56.8f, 41.1f, 87.4f, 23.4f)
                reflectiveCurveToRelative(41.1f, -56.8f, 23.4f, -87.4f)
                curveToRelative(-13.4f, -23.2f, -39.1f, -34.8f, -64f, -31.4f)
                lineToRelative(-17.6f, -30.7f)
                curveToRelative(-11f, 11.7f, -25f, 20.6f, -40.6f, 25.6f)
                lineToRelative(16.5f, 28.9f)
                curveToRelative(-3.8f, 4.8f, -6.8f, 10f, -9f, 15.6f)
                lineToRelative(-73.4f, 0f)
                curveToRelative(-2.2f, -5.6f, -5.3f, -10.8f, -9f, -15.6f)
                lineToRelative(33f, -57.7f)
                curveToRelative(4.1f, 0.8f, 8.4f, 1.3f, 12.8f, 1.3f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                reflectiveCurveToRelative(-28.7f, -64f, -64f, -64f)
                reflectiveCurveToRelative(-64f, 28.7f, -64f, 64f)
                curveToRelative(0f, 13.4f, 4.1f, 25.8f, 11.2f, 36.1f)
                lineToRelative(-34.6f, 60.5f)
                curveToRelative(-25f, -3.4f, -50.6f, 8.3f, -64f, 31.4f)
                close()
            }
        }.build()
        return _CommentNodes!!
    }

@Suppress("ObjectPropertyName")
private var _CommentNodes: ImageVector? = null
