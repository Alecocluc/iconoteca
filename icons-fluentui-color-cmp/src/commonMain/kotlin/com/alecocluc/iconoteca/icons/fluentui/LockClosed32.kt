package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockClosed32: ImageVector
    get() {
        if (_LockClosed32 != null) {
            return _LockClosed32!!
        }
        _LockClosed32 = ImageVector.Builder(
            name = "LockClosed32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(12.57f, 0.57f), end = Offset(20.53f, 15.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 8f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(29.71f, 31.31f), end = Offset(7.81f, 10.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(28f, 13.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 23.5f, 9f)
                horizontalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 4f, 13.5f)
                verticalLineToRelative(12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8.5f, 30f)
                horizontalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-12f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(17.0003f, 22.0046f), radius = 7.2801f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 20f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _LockClosed32!!
    }

@Suppress("ObjectPropertyName")
private var _LockClosed32: ImageVector? = null
