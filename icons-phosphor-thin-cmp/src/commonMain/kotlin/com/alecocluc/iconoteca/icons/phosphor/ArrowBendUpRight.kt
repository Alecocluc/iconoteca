package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowBendUpRight: ImageVector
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
                moveTo(226.83f, 106.83f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(214.34f, 108f)
                horizontalLineTo(128f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, -92f, 92f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcTo(100.11f, 100.11f, 0f, false, true, 128f, 100f)
                horizontalLineToRelative(86.34f)
                lineTo(173.17f, 58.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(4f, 4f, 0f, false, true, 226.83f, 106.83f)
                close()
            }
        }.build()
        return _ArrowBendUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpRight: ImageVector? = null
