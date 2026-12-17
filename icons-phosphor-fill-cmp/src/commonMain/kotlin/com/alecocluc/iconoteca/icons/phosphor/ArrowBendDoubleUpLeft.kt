package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowBendDoubleUpLeft: ImageVector
    get() {
        if (_ArrowBendDoubleUpLeft != null) {
            return _ArrowBendDoubleUpLeft!!
        }
        _ArrowBendDoubleUpLeft = ImageVector.Builder(
            name = "ArrowBendDoubleUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(85.66f, 146.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 85.66f, 61.66f)
                lineTo(43.31f, 104f)
                close()
                moveTo(136f, 96.3f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 136f, 152f)
                verticalLineTo(112.37f)
                arcTo(88.11f, 88.11f, 0f, false, true, 216f, 200f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(104.15f, 104.15f, 0f, false, false, 136f, 96.3f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpLeft: ImageVector? = null
