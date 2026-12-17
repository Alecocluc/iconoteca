package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowSquareUpLeft: ImageVector
    get() {
        if (_ArrowSquareUpLeft != null) {
            return _ArrowSquareUpLeft!!
        }
        _ArrowSquareUpLeft = ImageVector.Builder(
            name = "ArrowSquareUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(165.66f, 165.66f)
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
        return _ArrowSquareUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareUpLeft: ImageVector? = null
