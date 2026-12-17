package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowLineDownRight: ImageVector
    get() {
        if (_ArrowLineDownRight != null) {
            return _ArrowLineDownRight!!
        }
        _ArrowLineDownRight = ImageVector.Builder(
            name = "ArrowLineDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 40f)
                close()
                moveTo(195.06f, 96.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(144f, 140.69f)
                lineTo(85.66f, 82.34f)
                arcTo(8f, 8f, 0f, false, false, 74.34f, 93.66f)
                lineTo(132.69f, 152f)
                lineTo(90.34f, 194.34f)
                arcTo(8f, 8f, 0f, false, false, 96f, 208f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(104f)
                arcTo(8f, 8f, 0f, false, false, 195.06f, 96.61f)
                close()
            }
        }.build()
        return _ArrowLineDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDownRight: ImageVector? = null
