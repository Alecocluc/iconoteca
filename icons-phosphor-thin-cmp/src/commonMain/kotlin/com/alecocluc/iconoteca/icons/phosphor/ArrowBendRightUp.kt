package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowBendRightUp: ImageVector
    get() {
        if (_ArrowBendRightUp != null) {
            return _ArrowBendRightUp!!
        }
        _ArrowBendRightUp = ImageVector.Builder(
            name = "ArrowBendRightUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202.83f, 82.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(156f, 41.66f)
                verticalLineTo(128f)
                arcTo(100.11f, 100.11f, 0f, false, true, 56f, 228f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, 92f, -92f)
                verticalLineTo(41.66f)
                lineTo(106.83f, 82.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(48f, 48f)
                arcTo(4f, 4f, 0f, false, true, 202.83f, 82.83f)
                close()
            }
        }.build()
        return _ArrowBendRightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendRightUp: ImageVector? = null
