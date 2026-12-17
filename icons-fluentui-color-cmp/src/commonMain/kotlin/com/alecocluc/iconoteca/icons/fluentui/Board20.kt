package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Board20: ImageVector
    get() {
        if (_Board20 != null) {
            return _Board20!!
        }
        _Board20 = ImageVector.Builder(
            name = "Board20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF52D17C), start = Offset(7f, 9.5f), end = Offset(11.1f, 18.88f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(17f, 12f)
                lineToRelative(-3.5f, -0.5f)
                lineToRelative(-3.5f, 0.5f)
                lineToRelative(-0.5f, 2.5f)
                lineToRelative(0.5f, 2.5f)
                horizontalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF309C61), start = Offset(11f, 4f), end = Offset(16.33f, 10.74f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10f, 3f)
                lineToRelative(-0.5f, 4.5f)
                lineToRelative(0.5f, 4.5f)
                horizontalLineToRelative(7f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF1A7F7C), start = Offset(4f, 9f), end = Offset(9.46f, 14.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 17f)
                verticalLineTo(8f)
                lineToRelative(-3.5f, -0.5f)
                lineTo(3f, 8f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF64DE89), start = Offset(4f, 4f), end = Offset(6.07f, 9.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 3f)
                verticalLineToRelative(5f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _Board20!!
    }

@Suppress("ObjectPropertyName")
private var _Board20: ImageVector? = null
