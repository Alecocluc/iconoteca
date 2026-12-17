package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MinusCircle: ImageVector
    get() {
        if (_MinusCircle != null) {
            return _MinusCircle!!
        }
        _MinusCircle = ImageVector.Builder(
            name = "MinusCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(80f)
                arcTo(4f, 4f, 0f, false, true, 172f, 128f)
                close()
                moveToRelative(56f, 0f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92f, 92f, 0f, true, false, -92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 220f, 128f)
                close()
            }
        }.build()
        return _MinusCircle!!
    }

@Suppress("ObjectPropertyName")
private var _MinusCircle: ImageVector? = null
