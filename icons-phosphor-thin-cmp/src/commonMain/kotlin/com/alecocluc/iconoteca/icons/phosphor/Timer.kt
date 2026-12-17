package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Timer: ImageVector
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
                arcToRelative(92f, 92f, 0f, true, false, 92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 128f, 44f)
                close()
                moveToRelative(0f, 176f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 220f)
                close()
                moveTo(170.83f, 93.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-40f, 40f)
                arcToRelative(4f, 4f, 0f, true, true, -5.66f, -5.66f)
                lineToRelative(40f, -40f)
                arcTo(4f, 4f, 0f, false, true, 170.83f, 93.17f)
                close()
                moveTo(100f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(104f)
                arcTo(4f, 4f, 0f, false, true, 100f, 16f)
                close()
            }
        }.build()
        return _Timer!!
    }

@Suppress("ObjectPropertyName")
private var _Timer: ImageVector? = null
