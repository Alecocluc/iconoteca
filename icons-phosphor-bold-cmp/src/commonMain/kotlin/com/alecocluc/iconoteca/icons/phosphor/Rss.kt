package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Rss: ImageVector
    get() {
        if (_Rss != null) {
            return _Rss!!
        }
        _Rss = ImageVector.Builder(
            name = "Rss",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(101.74f, 154.26f)
                arcTo(75.53f, 75.53f, 0f, false, true, 124f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(52f, 52f, 0f, false, false, -52f, -52f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcTo(75.51f, 75.51f, 0f, false, true, 101.74f, 154.26f)
                close()
                moveTo(48f, 84f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcTo(100f, 100f, 0f, false, true, 148f, 208f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcTo(124f, 124f, 0f, false, false, 48f, 84f)
                close()
                moveToRelative(121.62f, 2.38f)
                arcTo(170.85f, 170.85f, 0f, false, false, 48f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(147f, 147f, 0f, false, true, 104.65f, 43.35f)
                arcTo(147f, 147f, 0f, false, true, 196f, 208f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcTo(170.85f, 170.85f, 0f, false, false, 169.62f, 86.38f)
                close()
                moveTo(52f, 188f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 52f, 188f)
                close()
            }
        }.build()
        return _Rss!!
    }

@Suppress("ObjectPropertyName")
private var _Rss: ImageVector? = null
