package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Star48: ImageVector
    get() {
        if (_Star48 != null) {
            return _Star48!!
        }
        _Star48 = ImageVector.Builder(
            name = "Star48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(43.99f, 43.86f), end = Offset(2.88f, 5.05f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.8f, 6.09f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, 4.4f, 0f)
                lineToRelative(4.85f, 9.83f)
                lineToRelative(10.85f, 1.57f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, 1.36f, 4.18f)
                lineToRelative(-7.85f, 7.66f)
                lineToRelative(1.85f, 10.8f)
                curveToRelative(0.34f, 2f, -1.76f, 3.53f, -3.56f, 2.59f)
                lineToRelative(-9.7f, -5.1f)
                lineToRelative(-9.7f, 5.1f)
                curveToRelative(-1.8f, 0.94f, -3.9f, -0.59f, -3.56f, -2.59f)
                lineToRelative(1.85f, -10.8f)
                lineToRelative(-7.85f, -7.66f)
                arcTo(2.45f, 2.45f, 0f, false, true, 6.1f, 17.5f)
                lineToRelative(10.85f, -1.57f)
                lineToRelative(4.85f, -9.83f)
                close()
            }
        }.build()
        return _Star48!!
    }

@Suppress("ObjectPropertyName")
private var _Star48: ImageVector? = null
