package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ArrowTrendingLines24: ImageVector
    get() {
        if (_ArrowTrendingLines24 != null) {
            return _ArrowTrendingLines24!!
        }
        _ArrowTrendingLines24 = ImageVector.Builder(
            name = "ArrowTrendingLines24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(21.11f, 9.31f), end = Offset(0.98f, 20.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 18f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                close()
                moveToRelative(5f, -4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(4f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(6f, -4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF22918B), 1f to Color(0xFF20AC9D), start = Offset(3.67f, 14f), end = Offset(22.35f, 1.54f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(-5.8f, 5.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(10f, 8.4f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2.8f, 2.8f)
                lineTo(18.59f, 4f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _ArrowTrendingLines24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingLines24: ImageVector? = null
