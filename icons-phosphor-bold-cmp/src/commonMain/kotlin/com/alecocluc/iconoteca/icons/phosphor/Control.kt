package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Control: ImageVector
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
                moveTo(208.49f, 128.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(128f, 65f)
                lineTo(64.49f, 128.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(72f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(72f, 72f)
                arcTo(12f, 12f, 0f, false, true, 208.49f, 128.49f)
                close()
            }
        }.build()
        return _Control!!
    }

@Suppress("ObjectPropertyName")
private var _Control: ImageVector? = null
