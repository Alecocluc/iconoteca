package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CommentSlash: ImageVector
    get() {
        if (_CommentSlash != null) {
            return _CommentSlash!!
        }
        _CommentSlash = ImageVector.Builder(
            name = "CommentSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -25f)
                curveTo(31.6f, -34.3f, 16.4f, -34.3f, 7f, -25f)
                reflectiveCurveTo(-2.3f, -0.4f, 7f, 9f)
                lineTo(535f, 537f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-96.6f, -96.6f)
                curveToRelative(44.4f, -43.2f, 71.6f, -101.8f, 71.6f, -166.5f)
                curveToRelative(0f, -132.5f, -114.6f, -240f, -256f, -240f)
                curveToRelative(-63f, 0f, -120.8f, 21.4f, -165.4f, 56.8f)
                lineTo(41f, -25f)
                close()
                moveToRelative(19.4f, 155f)
                curveTo(42.2f, 163f, 32f, 200.3f, 32f, 239.9f)
                curveTo(32f, 294.2f, 51.2f, 344.2f, 83.6f, 384.4f)
                lineTo(34.8f, 476.7f)
                curveToRelative(-4.8f, 9f, -3.3f, 20f, 3.6f, 27.5f)
                reflectiveCurveTo(56.1f, 514f, 65.5f, 510f)
                lineToRelative(118.4f, -50.7f)
                curveToRelative(31.8f, 13.3f, 67.1f, 20.7f, 104.1f, 20.7f)
                curveToRelative(36.4f, 0f, 70.9f, -7.1f, 102.3f, -19.9f)
                lineTo(60.3f, 130.1f)
                close()
            }
        }.build()
        return _CommentSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CommentSlash: ImageVector? = null
