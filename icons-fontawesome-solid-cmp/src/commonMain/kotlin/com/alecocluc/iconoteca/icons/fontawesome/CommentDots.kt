package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CommentDots: ImageVector
    get() {
        if (_CommentDots != null) {
            return _CommentDots!!
        }
        _CommentDots = ImageVector.Builder(
            name = "CommentDots",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 480f)
                curveToRelative(141.4f, 0f, 256f, -107.5f, 256f, -240f)
                reflectiveCurveTo(397.4f, 0f, 256f, 0f)
                reflectiveCurveTo(0f, 107.5f, 0f, 240f)
                curveToRelative(0f, 54.3f, 19.2f, 104.3f, 51.6f, 144.5f)
                lineTo(2.8f, 476.8f)
                curveToRelative(-4.8f, 9f, -3.3f, 20f, 3.6f, 27.5f)
                reflectiveCurveToRelative(17.8f, 9.8f, 27.1f, 5.8f)
                lineToRelative(118.4f, -50.7f)
                curveTo(183.7f, 472.6f, 218.9f, 480f, 256f, 480f)
                close()
                moveTo(128f, 208f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(96f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
            }
        }.build()
        return _CommentDots!!
    }

@Suppress("ObjectPropertyName")
private var _CommentDots: ImageVector? = null
