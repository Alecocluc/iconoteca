package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Star28: ImageVector
    get() {
        if (_Star28 != null) {
            return _Star28!!
        }
        _Star28 = ImageVector.Builder(
            name = "Star28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(25.25f, 25.12f), end = Offset(2.11f, 3.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.7f, 3.9f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 2.6f, 0f)
                lineTo(18f, 9.37f)
                lineToRelative(6.01f, 0.88f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 0.8f, 2.47f)
                lineToRelative(-4.35f, 4.24f)
                lineToRelative(1.03f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, 1.52f)
                lineTo(14f, 21.64f)
                lineToRelative(-5.38f, 2.83f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, -1.52f)
                lineToRelative(1.02f, -6f)
                lineToRelative(-4.35f, -4.24f)
                curveToRelative(-0.86f, -0.84f, -0.39f, -2.3f, 0.8f, -2.47f)
                lineToRelative(6.02f, -0.88f)
                lineToRelative(2.7f, -5.45f)
                close()
            }
        }.build()
        return _Star28!!
    }

@Suppress("ObjectPropertyName")
private var _Star28: ImageVector? = null
