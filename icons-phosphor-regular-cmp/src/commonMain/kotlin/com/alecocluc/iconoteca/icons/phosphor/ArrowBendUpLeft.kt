package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowBendUpLeft: ImageVector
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
                moveTo(232f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, -88f)
                horizontalLineTo(51.31f)
                lineToRelative(34.35f, 34.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 85.66f, 61.66f)
                lineTo(51.31f, 96f)
                horizontalLineTo(128f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 200f)
                close()
            }
        }.build()
        return _ArrowBendUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendUpLeft: ImageVector? = null
