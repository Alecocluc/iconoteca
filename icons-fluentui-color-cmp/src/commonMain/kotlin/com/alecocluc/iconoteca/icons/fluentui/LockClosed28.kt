package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockClosed28: ImageVector
    get() {
        if (_LockClosed28 != null) {
            return _LockClosed28!!
        }
        _LockClosed28 = ImageVector.Builder(
            name = "LockClosed28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(10.93f, 0.76f), end = Offset(18.32f, 12.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9f, 6.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 13.5f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(24.36f, 26.06f), end = Offset(6.66f, 9.95f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23f, 11.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 8f)
                horizontalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 4f, 11.75f)
                verticalLineToRelative(9.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 7.75f, 25f)
                horizontalLineToRelative(11.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 23f, 21.25f)
                verticalLineToRelative(-9.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(14.25f, 18f), radius = 5.4601f, tileMode = TileMode.Clamp),
            ) {
                moveTo(13.5f, 18f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _LockClosed28!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed28: ImageVector? = null
