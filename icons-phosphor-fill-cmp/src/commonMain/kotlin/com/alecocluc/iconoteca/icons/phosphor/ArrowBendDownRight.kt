package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowBendDownRight: ImageVector
    get() {
        if (_ArrowBendDownRight != null) {
            return _ArrowBendDownRight!!
        }
        _ArrowBendDownRight = ImageVector.Builder(
            name = "ArrowBendDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 157.66f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 168f, 200f)
                verticalLineTo(160f)
                horizontalLineTo(128f)
                arcTo(104.11f, 104.11f, 0f, false, true, 24f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, 88f)
                horizontalLineToRelative(40f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 157.66f)
                close()
            }
        }.build()
        return _ArrowBendDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDownRight: ImageVector? = null
