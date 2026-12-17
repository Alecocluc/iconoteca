package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowCircleUpLeft: ImageVector
    get() {
        if (_ArrowCircleUpLeft != null) {
            return _ArrowCircleUpLeft!!
        }
        _ArrowCircleUpLeft = ImageVector.Builder(
            name = "ArrowCircleUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(37.66f, 141.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(104f, 115.31f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(115.31f)
                lineToRelative(50.35f, 50.34f)
                arcTo(8f, 8f, 0f, false, true, 165.66f, 165.66f)
                close()
            }
        }.build()
        return _ArrowCircleUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUpLeft: ImageVector? = null
