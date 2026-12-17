package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendDoubleUpLeft: ImageVector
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
                moveTo(88.49f, 143.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(49f, 104f)
                close()
                moveTo(128f, 92f)
                horizontalLineTo(117f)
                lineToRelative(27.52f, -27.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(48f, 48f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(117f, 116f)
                horizontalLineToRelative(11f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, 84f, 84f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 92f)
                close()
            }
        }.build()
        return _ArrowBendDoubleUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDoubleUpLeft: ImageVector? = null
