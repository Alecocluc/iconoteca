package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Board16: ImageVector
    get() {
        if (_Board16 != null) {
            return _Board16!!
        }
        _Board16 = ImageVector.Builder(
            name = "Board16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF52D17C), start = Offset(4.67f, 7.18f), end = Offset(8.33f, 15.78f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(14f, 10f)
                lineToRelative(-3f, -1f)
                lineToRelative(-3f, 1f)
                lineToRelative(-1f, 2f)
                lineToRelative(1f, 2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF309C61), start = Offset(8.4f, 2.89f), end = Offset(13.08f, 9.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                lineTo(7f, 6f)
                lineToRelative(1f, 4f)
                horizontalLineToRelative(6f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF1A7F7C), start = Offset(2.86f, 6.42f), end = Offset(8.01f, 11.17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 14f)
                verticalLineTo(6f)
                lineTo(5f, 5f)
                lineTo(2f, 6f)
                verticalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF64DE89), start = Offset(2.86f, 2.8f), end = Offset(4.43f, 6.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 2f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _Board16!!
    }

@Suppress("ObjectPropertyName")
private var _Board16: ImageVector? = null
