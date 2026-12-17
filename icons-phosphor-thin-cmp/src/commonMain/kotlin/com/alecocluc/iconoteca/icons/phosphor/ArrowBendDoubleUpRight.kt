package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowBendDoubleUpRight: ImageVector
    get() {
        if (_ArrowBendDoubleUpRight != null) {
            return _ArrowBendDoubleUpRight!!
        }
        _ArrowBendDoubleUpRight = ImageVector.Builder(
            name = "ArrowBendDoubleUpRight",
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
                lineTo(218.34f, 104f)
                lineTo(173.17f, 58.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(4f, 4f, 0f, false, true, 226.83f, 106.83f)
                close()
                moveToRelative(-48f, -5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, 5.66f)
                lineTo(166.34f, 100f)
                horizontalLineTo(128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 28f, 200f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(92.1f, 92.1f, 0f, false, true, 92f, -92f)
                horizontalLineToRelative(38.34f)
                lineToRelative(-41.17f, 41.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(48f, -48f)
                arcTo(4f, 4f, 0f, false, false, 178.83f, 101.17f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpRight: ImageVector? = null
