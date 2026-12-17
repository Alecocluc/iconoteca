package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowCircleUp: ImageVector
    get() {
        if (_ArrowCircleUp != null) {
            return _ArrowCircleUp!!
        }
        _ArrowCircleUp = ImageVector.Builder(
            name = "ArrowCircleUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(36.24f, -102.24f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(134f, 102.49f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(102.49f)
                lineToRelative(-21.76f, 21.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUp: ImageVector? = null
