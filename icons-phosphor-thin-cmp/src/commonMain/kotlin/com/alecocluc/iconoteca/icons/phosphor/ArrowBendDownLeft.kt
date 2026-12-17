package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowBendDownLeft: ImageVector
    get() {
        if (_ArrowBendDownLeft != null) {
            return _ArrowBendDownLeft!!
        }
        _ArrowBendDownLeft = ImageVector.Builder(
            name = "ArrowBendDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 56f)
                arcTo(100.11f, 100.11f, 0f, false, true, 128f, 156f)
                horizontalLineTo(41.66f)
                lineToRelative(41.17f, 41.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(41.66f, 148f)
                horizontalLineTo(128f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, 92f, -92f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ArrowBendDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDownLeft: ImageVector? = null
