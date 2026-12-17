package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowUUpRight: ImageVector
    get() {
        if (_ArrowUUpRight != null) {
            return _ArrowUUpRight!!
        }
        _ArrowUUpRight = ImageVector.Builder(
            name = "ArrowUUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171.76f, 131.76f)
                lineTo(209.51f, 94f)
                horizontalLineTo(88f)
                arcToRelative(50f, 50f, 0f, false, false, 0f, 100f)
                horizontalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(88f)
                arcTo(62f, 62f, 0f, false, true, 88f, 82f)
                horizontalLineTo(209.51f)
                lineTo(171.76f, 44.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineToRelative(48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                close()
            }
        }.build()
        return _ArrowUUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUUpRight: ImageVector? = null
