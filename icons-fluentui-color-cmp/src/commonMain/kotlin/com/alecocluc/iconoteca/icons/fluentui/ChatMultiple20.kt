package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChatMultiple20: ImageVector
    get() {
        if (_ChatMultiple20 != null) {
            return _ChatMultiple20!!
        }
        _ChatMultiple20 = ImageVector.Builder(
            name = "ChatMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.63f to Color(0xFF3D35B1), 0.85f to Color(0xFF6553C9), 1f to Color(0xFF7660D3), center = Offset(8.5f, 8.5f), radius = 9.2195f, tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 5.67f, 9.67f)
                lineToRelative(0.8f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, 1.32f)
                lineToRelative(-2.5f, -0.7f)
                arcTo(6.5f, 6.5f, 0f, true, true, 11.5f, 5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(15.11f, 15.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.54f, 2f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -5.68f, 9.67f)
                lineToRelative(-0.8f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.21f, 1.32f)
                lineToRelative(2.49f, -0.7f)
                arcTo(6.5f, 6.5f, 0f, true, false, 8.54f, 2f)
                close()
            }
        }.build()
        return _ChatMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiple20: ImageVector? = null
