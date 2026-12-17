package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Rss: ImageVector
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
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(76f, 192f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 76f, 192f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, -40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, 56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 120f, 192f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, -72f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, 88f, 88f)
                arcTo(8f, 8f, 0f, false, true, 152f, 192f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcTo(104.11f, 104.11f, 0f, false, false, 72f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcTo(120.13f, 120.13f, 0f, false, true, 192f, 184f)
                arcTo(8f, 8f, 0f, false, true, 184f, 192f)
                close()
            }
        }.build()
        return _Rss!!
    }

@Suppress("ObjectPropertyName")
private var _Rss: ImageVector? = null
