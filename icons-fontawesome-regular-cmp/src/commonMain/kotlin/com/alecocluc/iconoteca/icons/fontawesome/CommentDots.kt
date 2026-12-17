package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CommentDots: ImageVector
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
                moveTo(0f, 240f)
                curveToRelative(0f, 54.4f, 19.3f, 104.6f, 51.9f, 144.9f)
                lineTo(3.1f, 474.3f)
                curveToRelative(-2f, 3.7f, -3.1f, 7.9f, -3.1f, 12.2f)
                curveToRelative(0f, 14.1f, 11.4f, 25.5f, 25.5f, 25.5f)
                curveToRelative(4f, 0f, 7.8f, -0.6f, 11.5f, -2.1f)
                lineTo(153.4f, 460f)
                curveToRelative(31.4f, 12.9f, 66.1f, 20f, 102.6f, 20f)
                curveToRelative(141.4f, 0f, 256f, -107.5f, 256f, -240f)
                reflectiveCurveTo(397.4f, 0f, 256f, 0f)
                reflectiveCurveTo(0f, 107.5f, 0f, 240f)
                close()
                moveTo(94f, 407.9f)
                curveToRelative(9.3f, -17.1f, 7.4f, -38.1f, -4.8f, -53.2f)
                curveToRelative(-26.1f, -32.3f, -41.2f, -71.9f, -41.2f, -114.7f)
                curveToRelative(0f, -103.2f, 90.2f, -192f, 208f, -192f)
                reflectiveCurveToRelative(208f, 88.8f, 208f, 192f)
                reflectiveCurveToRelative(-90.2f, 192f, -208f, 192f)
                curveToRelative(-30.2f, 0f, -58.7f, -5.9f, -84.3f, -16.4f)
                curveToRelative(-11.9f, -4.9f, -25.3f, -4.8f, -37.1f, 0.3f)
                lineTo(76f, 440.9f)
                lineTo(94f, 407.9f)
                close()
                moveTo(144f, 272f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveToRelative(144f, -32f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(80f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _CommentDots!!
    }

@Suppress("ObjectPropertyName")
private var _CommentDots: ImageVector? = null
