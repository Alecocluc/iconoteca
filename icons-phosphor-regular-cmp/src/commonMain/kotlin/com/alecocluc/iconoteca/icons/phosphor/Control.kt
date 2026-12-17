package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Control: ImageVector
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
                moveTo(205.66f, 125.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(128f, 59.31f)
                lineTo(61.66f, 125.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(72f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(72f, 72f)
                arcTo(8f, 8f, 0f, false, true, 205.66f, 125.66f)
                close()
            }
        }.build()
        return _Control!!
    }

@Suppress("ObjectPropertyName")
private var _Control: ImageVector? = null
