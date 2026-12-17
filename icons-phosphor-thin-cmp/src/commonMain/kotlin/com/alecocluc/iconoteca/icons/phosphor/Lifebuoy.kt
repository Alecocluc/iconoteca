package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Lifebuoy: ImageVector
    get() {
        if (_Lifebuoy != null) {
            return _Lifebuoy!!
        }
        _Lifebuoy = ImageVector.Builder(
            name = "Lifebuoy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(67.79f, 162.13f)
                lineToRelative(-34f, -34f)
                arcToRelative(43.92f, 43.92f, 0f, false, false, 0f, -56.28f)
                lineToRelative(34f, -34f)
                arcToRelative(91.83f, 91.83f, 0f, false, true, 0f, 124.26f)
                close()
                moveTo(92f, 128f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, 36f)
                arcTo(36f, 36f, 0f, false, true, 92f, 128f)
                close()
                moveToRelative(98.13f, -67.79f)
                lineToRelative(-34f, 34f)
                arcToRelative(43.92f, 43.92f, 0f, false, false, -56.28f, 0f)
                lineToRelative(-34f, -34f)
                arcToRelative(91.83f, 91.83f, 0f, false, true, 124.26f, 0f)
                close()
                moveTo(60.21f, 65.87f)
                lineToRelative(34f, 34f)
                arcToRelative(43.92f, 43.92f, 0f, false, false, 0f, 56.28f)
                lineToRelative(-34f, 34f)
                arcToRelative(91.83f, 91.83f, 0f, false, true, 0f, -124.26f)
                close()
                moveToRelative(5.66f, 129.92f)
                lineToRelative(34f, -34f)
                arcToRelative(43.92f, 43.92f, 0f, false, false, 56.28f, 0f)
                lineToRelative(34f, 34f)
                arcToRelative(91.83f, 91.83f, 0f, false, true, -124.26f, 0f)
                close()
            }
        }.build()
        return _Lifebuoy!!
    }

@Suppress("ObjectPropertyName")
private var _Lifebuoy: ImageVector? = null
