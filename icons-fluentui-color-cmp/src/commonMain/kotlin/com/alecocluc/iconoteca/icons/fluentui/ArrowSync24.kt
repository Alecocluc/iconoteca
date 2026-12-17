package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ArrowSync24: ImageVector
    get() {
        if (_ArrowSync24 != null) {
            return _ArrowSync24!!
        }
        _ArrowSync24 = ImageVector.Builder(
            name = "ArrowSync24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF22918B), 1f to Color(0xFF20AC9D), start = Offset(16.8f, 19.48f), end = Offset(7.2f, 0.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.05f, 5.03f)
                arcToRelative(1f, 1f, 0f, false, false, 0.2f, 1.4f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, -3.17f, 12.49f)
                lineToRelative(0.71f, -0.71f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, -1.42f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, -1.42f)
                lineToRelative(-0.84f, -0.84f)
                arcToRelative(9f, 9f, 0f, false, false, 4.5f, -16.11f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0.19f)
                close()
                moveToRelative(-1.93f, -1.74f)
                lineTo(11.62f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.5f, 1.32f)
                lineToRelative(0.09f, 0.1f)
                lineToRelative(0.84f, 0.84f)
                arcToRelative(9f, 9f, 0f, false, false, -4.78f, 15.9f)
                arcToRelative(1f, 1f, 0f, false, false, 1.28f, -1.55f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, 3.37f, -12.32f)
                lineToRelative(-0.71f, 0.71f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, 1.5f)
                lineToRelative(0.1f, -0.08f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.07f, -1.32f)
                lineToRelative(-0.08f, -0.1f)
                close()
            }
        }.build()
        return _ArrowSync24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSync24: ImageVector? = null
