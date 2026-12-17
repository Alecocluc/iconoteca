package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Warning24: ImageVector
    get() {
        if (_Warning24 != null) {
            return _Warning24!!
        }
        _Warning24 = ImageVector.Builder(
            name = "Warning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(5.12f, -0.39f), end = Offset(16.72f, 23.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.03f, 3.66f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.94f, 0f)
                lineToRelative(7.74f, 14f)
                arcTo(2.25f, 2.25f, 0f, false, true, 19.74f, 21f)
                horizontalLineTo(4.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.97f, -3.34f)
                lineToRelative(7.75f, -14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(9.34f, 8.5f), end = Offset(13.75f, 18.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 17f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-0.26f, -7.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(4.5f)
                lineToRelative(0.02f, 0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.49f, -0.1f)
                verticalLineToRelative(-4.5f)
                lineToRelative(-0.01f, -0.1f)
                close()
            }
        }.build()
        return _Warning24!!
    }

@Suppress("ObjectPropertyName")
private var _Warning24: ImageVector? = null
