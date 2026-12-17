package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockClosed16: ImageVector
    get() {
        if (_LockClosed16 != null) {
            return _LockClosed16!!
        }
        _LockClosed16 = ImageVector.Builder(
            name = "LockClosed16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(6.29f, -0.26f), end = Offset(10.67f, 7.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 3.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(14.86f, 14.63f), end = Offset(4.4f, 4.4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 4f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(8.5f, 10f), radius = 3.64f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _LockClosed16!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed16: ImageVector? = null
