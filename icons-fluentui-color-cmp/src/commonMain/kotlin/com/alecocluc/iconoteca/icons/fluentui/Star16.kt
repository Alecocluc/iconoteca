package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Star16: ImageVector
    get() {
        if (_Star16 != null) {
            return _Star16!!
        }
        _Star16 = ImageVector.Builder(
            name = "Star16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(14.5f, 14.33f), end = Offset(1.13f, 1.72f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.2f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 1.6f, 0f)
                lineToRelative(1.53f, 3.08f)
                lineToRelative(3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, 1.53f)
                lineToRelative(-2.46f, 2.4f)
                lineToRelative(0.58f, 3.39f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, 0.95f)
                lineTo(8f, 12.35f)
                lineToRelative(-3.04f, 1.6f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, -0.95f)
                lineToRelative(0.57f, -3.39f)
                lineToRelative(-2.46f, -2.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, -1.53f)
                lineToRelative(3.4f, -0.5f)
                lineTo(7.2f, 2.1f)
                close()
            }
        }.build()
        return _Star16!!
    }

@Suppress("ObjectPropertyName")
private var _Star16: ImageVector? = null
