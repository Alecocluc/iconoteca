package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ErrorCircle16: ImageVector
    get() {
        if (_ErrorCircle16 != null) {
            return _ErrorCircle16!!
        }
        _ErrorCircle16 = ImageVector.Builder(
            name = "ErrorCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(3.88f, 0.13f), end = Offset(11.75f, 15.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(6f, 4.5f), end = Offset(9.21f, 11.84f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(0f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.41f)
                verticalLineTo(8.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4.91f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 4.5f)
                close()
            }
        }.build()
        return _ErrorCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _ErrorCircle16: ImageVector? = null
