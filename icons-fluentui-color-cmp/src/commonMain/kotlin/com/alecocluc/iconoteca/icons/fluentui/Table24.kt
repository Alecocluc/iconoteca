package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Table24: ImageVector
    get() {
        if (_Table24 != null) {
            return _Table24!!
        }
        _Table24 = ImageVector.Builder(
            name = "Table24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF98F0B0), start = Offset(4.29f, 4.29f), end = Offset(19.71f, 19.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 3f)
                horizontalLineToRelative(10f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(10f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-10f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-10f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF1A7F7C), start = Offset(3f, 3f), end = Offset(21f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 21f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(1.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(5f, -6.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                close()
                moveTo(21f, 8f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(16f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-6.5f, -5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveTo(8f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                close()
                moveTo(3f, 16f)
                verticalLineToRelative(1.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(11.5f, -6.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _Table24!!
    }

@Suppress("ObjectPropertyName")
private var _Table24: ImageVector? = null
