package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Rss: ImageVector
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
                moveTo(96.08f, 159.92f)
                arcTo(67.52f, 67.52f, 0f, false, true, 116f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(60f, 60f, 0f, false, false, -60f, -60f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcTo(67.52f, 67.52f, 0f, false, true, 96.08f, 159.92f)
                close()
                moveTo(48f, 92f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcTo(108f, 108f, 0f, false, true, 156f, 208f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcTo(116f, 116f, 0f, false, false, 48f, 92f)
                close()
                moveToRelative(116f, 0f)
                arcTo(162.92f, 162.92f, 0f, false, false, 48f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcTo(155f, 155f, 0f, false, true, 158.31f, 97.69f)
                arcTo(155f, 155f, 0f, false, true, 204f, 208f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcTo(162.92f, 162.92f, 0f, false, false, 164f, 92f)
                close()
                moveTo(52f, 196f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 52f, 196f)
                close()
            }
        }.build()
        return _Rss!!
    }

@Suppress("ObjectPropertyName")
private var _Rss: ImageVector? = null
