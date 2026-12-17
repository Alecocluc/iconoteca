package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowBendDownRight: ImageVector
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
                moveTo(226.83f, 154.83f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(214.34f, 156f)
                horizontalLineTo(128f)
                arcTo(100.11f, 100.11f, 0f, false, true, 28f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, 92f, 92f)
                horizontalLineToRelative(86.34f)
                lineToRelative(-41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(4f, 4f, 0f, false, true, 226.83f, 154.83f)
                close()
            }
        }.build()
        return _ArrowBendDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDownRight: ImageVector? = null
