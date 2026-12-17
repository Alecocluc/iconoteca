package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataScatter24: ImageVector
    get() {
        if (_DataScatter24 != null) {
            return _DataScatter24!!
        }
        _DataScatter24 = ImageVector.Builder(
            name = "DataScatter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0078D4), start = Offset(6.75f, 6.25f), end = Offset(13.2f, 13.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 0.64f to Color(0xFFEA71EF), start = Offset(18f, 18f), end = Offset(8.4f, 8.4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(19.5f, 8.9f), end = Offset(15.2f, 4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 7f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(19.31f, 4.13f), end = Offset(3.56f, 27.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(13.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 21f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 17.5f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _DataScatter24!!
    }

@Suppress("ObjectPropertyName")
private var _DataScatter24: ImageVector? = null
