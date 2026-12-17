package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowBendUpRight: ImageVector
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
                moveTo(229.66f, 109.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(204.69f, 112f)
                horizontalLineTo(128f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcTo(104.11f, 104.11f, 0f, false, true, 128f, 96f)
                horizontalLineToRelative(76.69f)
                lineTo(170.34f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 109.66f)
                close()
            }
        }.build()
        return _ArrowBendUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpRight: ImageVector? = null
