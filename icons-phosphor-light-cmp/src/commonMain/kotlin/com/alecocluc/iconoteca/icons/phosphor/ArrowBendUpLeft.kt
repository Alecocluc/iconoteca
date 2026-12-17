package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowBendUpLeft: ImageVector
    get() {
        if (_ArrowBendUpLeft != null) {
            return _ArrowBendUpLeft!!
        }
        _ArrowBendUpLeft = ImageVector.Builder(
            name = "ArrowBendUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 200f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(90.1f, 90.1f, 0f, false, false, -90f, -90f)
                horizontalLineTo(46.49f)
                lineToRelative(37.75f, 37.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(46.49f, 98f)
                horizontalLineTo(128f)
                arcTo(102.12f, 102.12f, 0f, false, true, 230f, 200f)
                close()
            }
        }.build()
        return _ArrowBendUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpLeft: ImageVector? = null
