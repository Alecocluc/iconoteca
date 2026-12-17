package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowBendDoubleUpLeft: ImageVector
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
                moveTo(84.24f, 147.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(40.49f, 104f)
                close()
                moveTo(128f, 98f)
                horizontalLineTo(94.49f)
                lineToRelative(37.75f, -37.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-48f, 48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(48f, 48f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(94.49f, 110f)
                horizontalLineTo(128f)
                arcToRelative(90.1f, 90.1f, 0f, false, true, 90f, 90f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 98f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpLeft: ImageVector? = null
