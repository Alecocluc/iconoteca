package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Star32: ImageVector
    get() {
        if (_Star32 != null) {
            return _Star32!!
        }
        _Star32 = ImageVector.Builder(
            name = "Star32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(29f, 28.56f), end = Offset(2.16f, 3.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.65f, 3.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.7f, 0f)
                lineToRelative(3.2f, 6.52f)
                lineToRelative(7.17f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.83f, 2.55f)
                lineToRelative(-5.2f, 5.1f)
                lineToRelative(1.23f, 7.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.18f, 1.58f)
                lineTo(16f, 24.44f)
                lineToRelative(-6.4f, 3.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.18f, -1.58f)
                lineToRelative(1.23f, -7.18f)
                lineToRelative(-5.2f, -5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.83f, -2.55f)
                lineToRelative(7.18f, -1.05f)
                lineToRelative(3.2f, -6.52f)
                close()
            }
        }.build()
        return _Star32!!
    }

@Suppress("ObjectPropertyName")
private var _Star32: ImageVector? = null
