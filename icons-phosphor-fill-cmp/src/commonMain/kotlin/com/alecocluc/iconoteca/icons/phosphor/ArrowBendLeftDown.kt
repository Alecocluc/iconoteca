package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowBendLeftDown: ImageVector
    get() {
        if (_ArrowBendLeftDown != null) {
            return _ArrowBendLeftDown!!
        }
        _ArrowBendLeftDown = ImageVector.Builder(
            name = "ArrowBendLeftDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, 88f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 56f, 168f)
                horizontalLineTo(96f)
                verticalLineTo(128f)
                arcTo(104.11f, 104.11f, 0f, false, true, 200f, 24f)
                arcTo(8f, 8f, 0f, false, true, 208f, 32f)
                close()
            }
        }.build()
        return _ArrowBendLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftDown: ImageVector? = null
