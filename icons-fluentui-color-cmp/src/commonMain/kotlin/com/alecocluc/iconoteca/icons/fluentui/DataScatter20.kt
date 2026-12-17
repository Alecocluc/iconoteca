package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataScatter20: ImageVector
    get() {
        if (_DataScatter20 != null) {
            return _DataScatter20!!
        }
        _DataScatter20 = ImageVector.Builder(
            name = "DataScatter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0078D4), start = Offset(5.63f, 5.21f), end = Offset(11f, 11.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 0.64f to Color(0xFFEA71EF), start = Offset(15f, 15f), end = Offset(7f, 7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 12.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(16.58f, 7.08f), end = Offset(13f, 3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(16.5f, 3f), end = Offset(2.5f, 23.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 15.25f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _DataScatter20!!
    }

@Suppress("ObjectPropertyName")
private var _DataScatter20: ImageVector? = null
