package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Moon: ImageVector
    get() {
        if (_Moon != null) {
            return _Moon!!
        }
        _Moon = ImageVector.Builder(
            name = "Moon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.72f, 145.06f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -1f)
                arcTo(92.08f, 92.08f, 0f, false, true, 111.94f, 29.27f)
                arcToRelative(4f, 4f, 0f, false, false, -5f, -5f)
                arcTo(100.78f, 100.78f, 0f, false, false, 56.08f, 59.88f)
                arcToRelative(100f, 100f, 0f, false, false, 140f, 140f)
                arcToRelative(100.78f, 100.78f, 0f, false, false, 35.59f, -50.87f)
                arcTo(4f, 4f, 0f, false, false, 230.72f, 145.06f)
                close()
                moveTo(191.3f, 193.53f)
                arcTo(92f, 92f, 0f, false, true, 62.47f, 64.7f)
                arcToRelative(93f, 93f, 0f, false, true, 39.88f, -30.35f)
                arcToRelative(100.09f, 100.09f, 0f, false, false, 119.3f, 119.3f)
                arcTo(93f, 93f, 0f, false, true, 191.3f, 193.53f)
                close()
            }
        }.build()
        return _Moon!!
    }

@Suppress("ObjectPropertyName")
private var _Moon: ImageVector? = null
