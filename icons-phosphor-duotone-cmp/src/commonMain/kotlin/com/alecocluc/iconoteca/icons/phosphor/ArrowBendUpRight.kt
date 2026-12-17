package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendUpRight: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 104f)
                lineToRelative(-48f, 48f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 98.34f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 168f, 56f)
                verticalLineTo(96f)
                horizontalLineTo(128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 24f, 200f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, 88f, -88f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 229.66f, 98.34f)
                close()
                moveTo(184f, 132.69f)
                verticalLineTo(75.31f)
                lineTo(212.69f, 104f)
                close()
            }
        }.build()
        return _ArrowBendUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpRight: ImageVector? = null
