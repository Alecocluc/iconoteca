package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Timer: ImageVector
    get() {
        if (_Timer != null) {
            return _Timer!!
        }
        _Timer = ImageVector.Builder(
            name = "Timer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 42f)
                arcToRelative(94f, 94f, 0f, true, false, 94f, 94f)
                arcTo(94.11f, 94.11f, 0f, false, false, 128f, 42f)
                close()
                moveToRelative(0f, 176f)
                arcToRelative(82f, 82f, 0f, true, true, 82f, -82f)
                arcTo(82.1f, 82.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(172.24f, 91.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-40f, 40f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, -8.48f)
                lineToRelative(40f, -40f)
                arcTo(6f, 6f, 0f, false, true, 172.24f, 91.76f)
                close()
                moveTo(98f, 16f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(104f)
                arcTo(6f, 6f, 0f, false, true, 98f, 16f)
                close()
            }
        }.build()
        return _Timer!!
    }

@Suppress("ObjectPropertyName")
private var _Timer: ImageVector? = null
