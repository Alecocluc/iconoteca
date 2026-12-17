package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowBendUpRight: ImageVector
    get() {
        if (_ArrowBendUpRight != null) {
            return _ArrowBendUpRight!!
        }
        _ArrowBendUpRight = ImageVector.Builder(
            name = "ArrowBendUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.24f, 108.24f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(209.51f, 110f)
                horizontalLineTo(128f)
                arcToRelative(90.1f, 90.1f, 0f, false, false, -90f, 90f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcTo(102.12f, 102.12f, 0f, false, true, 128f, 98f)
                horizontalLineToRelative(81.51f)
                lineTo(171.76f, 60.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineToRelative(48f, 48f)
                arcTo(6f, 6f, 0f, false, true, 228.24f, 108.24f)
                close()
            }
        }.build()
        return _ArrowBendUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpRight: ImageVector? = null
