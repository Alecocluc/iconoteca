package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Board28: ImageVector
    get() {
        if (_Board28 != null) {
            return _Board28!!
        }
        _Board28 = ImageVector.Builder(
            name = "Board28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF52D17C), start = Offset(9f, 14.09f), end = Offset(14.58f, 28.12f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(25f, 18f)
                lineToRelative(-5.5f, -1f)
                lineToRelative(-5.5f, 1f)
                lineToRelative(-1f, 3.5f)
                lineToRelative(1f, 3.5f)
                horizontalLineToRelative(7.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(18f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF309C61), start = Offset(15.4f, 4.67f), end = Offset(24.36f, 15.55f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(14f, 3f)
                lineToRelative(-1f, 7.5f)
                lineToRelative(1f, 7.5f)
                horizontalLineToRelative(11f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF1A7F7C), start = Offset(4.57f, 12.37f), end = Offset(13.19f, 21.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 25f)
                verticalLineTo(11f)
                lineToRelative(-5.5f, -1f)
                lineTo(3f, 11f)
                verticalLineToRelative(10.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF64DE89), start = Offset(4.57f, 4.6f), end = Offset(7.93f, 12.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 3f)
                verticalLineToRelative(8f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _Board28!!
    }

@Suppress("ObjectPropertyName")
private var _Board28: ImageVector? = null
