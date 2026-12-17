package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendUpLeft: ImageVector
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
                moveTo(236f, 200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, -84f, -84f)
                horizontalLineTo(61f)
                lineToRelative(27.52f, 27.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(61f, 92f)
                horizontalLineToRelative(67f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 200f)
                close()
            }
        }.build()
        return _ArrowBendUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpLeft: ImageVector? = null
