package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Code20: ImageVector
    get() {
        if (_Code20 != null) {
            return _Code20!!
        }
        _Code20 = ImageVector.Builder(
            name = "Code20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFC76EFB), 1f to Color(0xFF8B52F4), start = Offset(2f, 1.5f), end = Offset(19f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.86f, 2.57f)
                arcToRelative(1f, 1f, 0f, false, true, 0.57f, 1.29f)
                lineToRelative(-5f, 13f)
                arcToRelative(1f, 1f, 0f, true, true, -1.86f, -0.72f)
                lineToRelative(5f, -13f)
                arcToRelative(1f, 1f, 0f, false, true, 1.29f, -0.57f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFC76EFB), 1f to Color(0xFF8B52F4), start = Offset(2f, 1.5f), end = Offset(19f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.15f, 5.74f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, 1.41f)
                lineTo(3.83f, 10f)
                lineToRelative(2.44f, 2.85f)
                arcToRelative(1f, 1f, 0f, false, true, -1.52f, 1.3f)
                lineToRelative(-3f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.3f)
                lineToRelative(3f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -0.1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFC76EFB), 1f to Color(0xFF8B52F4), start = Offset(2f, 1.5f), end = Offset(19f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.74f, 7.15f)
                arcToRelative(1f, 1f, 0f, false, true, 1.52f, -1.3f)
                lineToRelative(3f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.3f)
                lineToRelative(-3f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.52f, -1.3f)
                lineTo(16.18f, 10f)
                lineToRelative(-2.44f, -2.85f)
                close()
            }
        }.build()
        return _Code20!!
    }

@Suppress("ObjectPropertyName")
private var _Code20: ImageVector? = null
