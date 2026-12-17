package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataScatter32: ImageVector
    get() {
        if (_DataScatter32 != null) {
            return _DataScatter32!!
        }
        _DataScatter32 = ImageVector.Builder(
            name = "DataScatter32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0078D4), start = Offset(9f, 8.33f), end = Offset(17.61f, 18.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 8f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 0.64f to Color(0xFFEA71EF), start = Offset(24f, 24f), end = Offset(11.2f, 11.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 16f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(26.33f, 11.53f), end = Offset(20.6f, 5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23f, 5f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(26.56f, 4.63f), end = Offset(3.81f, 38.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.25f, 3f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(20.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(20.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(7.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 3f, 24.75f)
                verticalLineTo(4.25f)
                curveTo(3f, 3.56f, 3.56f, 3f, 4.25f, 3f)
                close()
            }
        }.build()
        return _DataScatter32!!
    }

@Suppress("ObjectPropertyName")
private var _DataScatter32: ImageVector? = null
