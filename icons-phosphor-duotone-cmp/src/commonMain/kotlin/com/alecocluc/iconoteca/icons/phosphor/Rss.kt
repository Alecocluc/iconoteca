package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Rss: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                arcTo(160f, 160f, 0f, false, true, 208f, 208f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(98.91f, 157.09f)
                arcTo(71.53f, 71.53f, 0f, false, true, 120f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(56f, 56f, 0f, false, false, -56f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcTo(71.53f, 71.53f, 0f, false, true, 98.91f, 157.09f)
                close()
                moveTo(48f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcTo(104f, 104f, 0f, false, true, 152f, 208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(120f, 120f, 0f, false, false, 48f, 88f)
                close()
                moveToRelative(118.79f, 1.21f)
                arcTo(166.89f, 166.89f, 0f, false, false, 48f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(151f, 151f, 0f, false, true, 107.48f, 44.52f)
                arcTo(151f, 151f, 0f, false, true, 200f, 208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(166.9f, 166.9f, 0f, false, false, 166.79f, 89.21f)
                close()
                moveTo(52f, 192f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 52f, 192f)
                close()
            }
        }.build()
        return _Rss!!
    }

@Suppress("ObjectPropertyName")
private var _Rss: ImageVector? = null
