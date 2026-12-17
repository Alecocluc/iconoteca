package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Control: ImageVector
    get() {
        if (_Control != null) {
            return _Control!!
        }
        _Control = ImageVector.Builder(
            name = "Control",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(207.39f, 123.06f)
                arcTo(8f, 8f, 0f, false, true, 200f, 128f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(72f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(72f, 72f)
                arcTo(8f, 8f, 0f, false, true, 207.39f, 123.06f)
                close()
            }
        }.build()
        return _Control!!
    }

@Suppress("ObjectPropertyName")
private var _Control: ImageVector? = null
