package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowBendDoubleUpRight: ImageVector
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
                moveTo(229.66f, 109.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(212.69f, 104f)
                lineTo(170.34f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 109.66f)
                close()
                moveToRelative(-48f, -11.32f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(156.69f, 96f)
                horizontalLineTo(128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 24f, 200f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, 88f, -88f)
                horizontalLineToRelative(28.69f)
                lineToRelative(-34.35f, 34.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 181.66f, 98.34f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpRight: ImageVector? = null
