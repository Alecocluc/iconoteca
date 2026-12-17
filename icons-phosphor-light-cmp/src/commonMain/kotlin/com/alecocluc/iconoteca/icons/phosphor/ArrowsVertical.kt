package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsVertical: ImageVector
    get() {
        if (_ArrowsVertical != null) {
            return _ArrowsVertical!!
        }
        _ArrowsVertical = ImageVector.Builder(
            name = "ArrowsVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164.24f, 195.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(122f, 217.51f)
                verticalLineToRelative(-179f)
                lineTo(100.24f, 60.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(32f, 32f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(134f, 38.49f)
                verticalLineToRelative(179f)
                lineToRelative(21.76f, -21.75f)
                arcTo(6f, 6f, 0f, false, true, 164.24f, 195.76f)
                close()
            }
        }.build()
        return _ArrowsVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsVertical: ImageVector? = null
