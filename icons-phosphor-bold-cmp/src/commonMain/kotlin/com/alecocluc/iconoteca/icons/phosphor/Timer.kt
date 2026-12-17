package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Timer: ImageVector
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
                moveTo(128f, 44f)
                arcToRelative(96f, 96f, 0f, true, false, 96f, 96f)
                arcTo(96.11f, 96.11f, 0f, false, false, 128f, 44f)
                close()
                moveToRelative(0f, 168f)
                arcToRelative(72f, 72f, 0f, true, true, 72f, -72f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 212f)
                close()
                moveTo(164.49f, 99.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-28f, 28f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(28f, -28f)
                arcTo(12f, 12f, 0f, false, true, 164.49f, 99.51f)
                close()
                moveTo(92f, 16f)
                arcTo(12f, 12f, 0f, false, true, 104f, 4f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 92f, 16f)
                close()
            }
        }.build()
        return _Timer!!
    }

@Suppress("ObjectPropertyName")
private var _Timer: ImageVector? = null
