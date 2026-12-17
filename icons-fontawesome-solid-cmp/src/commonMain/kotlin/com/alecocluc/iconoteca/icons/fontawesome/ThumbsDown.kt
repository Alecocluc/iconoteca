package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ThumbsDown: ImageVector
    get() {
        if (_ThumbsDown != null) {
            return _ThumbsDown!!
        }
        _ThumbsDown = ImageVector.Builder(
            name = "ThumbsDown",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                curveToRelative(0f, 6.3f, -1.3f, 12.2f, -3.4f, 17.7f)
                curveToRelative(20.4f, 5.5f, 35.4f, 24.1f, 35.4f, 46.3f)
                curveToRelative(0f, 9.1f, -2.6f, 17.6f, -7f, 24.9f)
                curveToRelative(22.2f, 4.2f, 39f, 23.7f, 39f, 47.1f)
                curveToRelative(0f, 19.7f, -11.9f, 36.6f, -28.9f, 44f)
                curveToRelative(17f, 7.4f, 28.9f, 24.3f, 28.9f, 44f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-160f, 0f)
                lineToRelative(28.2f, 70.4f)
                curveToRelative(2.5f, 6.3f, 3.8f, 13.1f, 3.8f, 19.9f)
                lineToRelative(0f, 4.2f)
                curveToRelative(0f, 27.3f, -22.1f, 49.4f, -49.4f, 49.4f)
                curveToRelative(-18.7f, 0f, -35.8f, -10.6f, -44.2f, -27.3f)
                lineTo(170.1f, 356.3f)
                curveToRelative(-6.7f, -13.3f, -10.1f, -28f, -10.1f, -42.9f)
                lineToRelative(0f, -186.6f)
                curveToRelative(0f, -19.4f, 8.9f, -37.8f, 24f, -50f)
                lineToRelative(12.2f, -9.7f)
                curveTo(224.6f, 44.4f, 259.8f, 32f, 296.1f, 32f)
                lineTo(384f, 32f)
                close()
                moveTo(80f, 96f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-48f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineTo(0f, 128f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(48f, 0f)
                close()
            }
        }.build()
        return _ThumbsDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsDown: ImageVector? = null
