package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowBendDoubleUpLeft: ImageVector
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
                moveTo(128f, 96f)
                horizontalLineTo(99.31f)
                lineToRelative(34.35f, -34.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(99.31f, 112f)
                horizontalLineTo(128f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, 88f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 96f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpLeft: ImageVector? = null
