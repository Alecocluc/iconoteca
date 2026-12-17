package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Code24: ImageVector
    get() {
        if (_Code24 != null) {
            return _Code24!!
        }
        _Code24 = ImageVector.Builder(
            name = "Code24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFC76EFB), 1f to Color(0xFF8B52F4), start = Offset(2.59f, 2.93f), end = Offset(20.69f, 22.31f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(8.09f, 18.61f)
                lineToRelative(6f, -14f)
                arcToRelative(1f, 1f, 0f, false, true, 1.87f, 0.67f)
                lineToRelative(-0.04f, 0.11f)
                lineToRelative(-6f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, -1.87f, -0.67f)
                lineToRelative(0.04f, -0.1f)
                lineToRelative(6f, -14.01f)
                lineToRelative(-6f, 14f)
                close()
                moveToRelative(-5.8f, -7.32f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.5f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineTo(4.4f, 12f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.49f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, 4f)
                close()
                moveToRelative(14f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.5f, -1.33f)
                lineToRelative(0.08f, -0.1f)
                lineTo(19.6f, 12f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _Code24!!
    }

@Suppress("ObjectPropertyName")
private var _Code24: ImageVector? = null
