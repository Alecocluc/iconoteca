package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowBendDoubleUpRight: ImageVector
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
                moveTo(228.24f, 108.24f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(215.51f, 104f)
                lineTo(171.76f, 60.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineToRelative(48f, 48f)
                arcTo(6f, 6f, 0f, false, true, 228.24f, 108.24f)
                close()
                moveToRelative(-48f, -8.48f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.48f)
                lineTo(161.51f, 98f)
                horizontalLineTo(128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 26f, 200f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(90.1f, 90.1f, 0f, false, true, 90f, -90f)
                horizontalLineToRelative(33.51f)
                lineToRelative(-37.75f, 37.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(48f, -48f)
                arcTo(6f, 6f, 0f, false, false, 180.24f, 99.76f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpRight: ImageVector? = null
