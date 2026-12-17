package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Control: ImageVector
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
                moveTo(204.24f, 124.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(128f, 56.49f)
                lineTo(60.24f, 124.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(72f, -72f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(72f, 72f)
                arcTo(6f, 6f, 0f, false, true, 204.24f, 124.24f)
                close()
            }
        }.build()
        return _Control!!
    }

@Suppress("ObjectPropertyName")
private var _Control: ImageVector? = null
