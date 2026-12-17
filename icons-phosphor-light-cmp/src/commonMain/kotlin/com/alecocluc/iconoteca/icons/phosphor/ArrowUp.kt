package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowUp: ImageVector
    get() {
        if (_ArrowUp != null) {
            return _ArrowUp!!
        }
        _ArrowUp = ImageVector.Builder(
            name = "ArrowUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.24f, 116.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(134f, 54.49f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(54.49f)
                lineTo(60.24f, 116.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(72f, -72f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(72f, 72f)
                arcTo(6f, 6f, 0f, false, true, 204.24f, 116.24f)
                close()
            }
        }.build()
        return _ArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp: ImageVector? = null
