package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowBendLeftUp: ImageVector
    get() {
        if (_ArrowBendLeftUp != null) {
            return _ArrowBendLeftUp!!
        }
        _ArrowBendLeftUp = ImageVector.Builder(
            name = "ArrowBendLeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                arcTo(104.11f, 104.11f, 0f, false, true, 96f, 128f)
                verticalLineTo(88f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 152f, 88f)
                horizontalLineTo(112f)
                verticalLineToRelative(40f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, 88f)
                arcTo(8f, 8f, 0f, false, true, 208f, 224f)
                close()
            }
        }.build()
        return _ArrowBendLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftUp: ImageVector? = null
