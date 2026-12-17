package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Options32: ImageVector
    get() {
        if (_Options32 != null) {
            return _Options32!!
        }
        _Options32 = ImageVector.Builder(
            name = "Options32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF8C959B), 1f to Color(0xFFA3ACB5), start = Offset(31.75f, 25.6f), end = Offset(18.41f, -3.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(20.67f, 9f), radius = 6.3333f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(11.5f, 23f), radius = 6f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF8C959B), 1f to Color(0xFFA3ACB5), start = Offset(31.75f, 25.6f), end = Offset(18.41f, -3.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 23f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(20.67f, 9f), radius = 6.3333f, tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 23f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.55f to Color(0xFF70777D), 1f to Color(0x0070777D), center = Offset(11.5f, 23f), radius = 6f, tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 23f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29B4FB), 1f to Color(0xFF2764E7), start = Offset(7.93f, 18.5f), end = Offset(15.13f, 27.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.03f, 23f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29B4FB), 1f to Color(0xFF2764E7), start = Offset(16.87f, 4.5f), end = Offset(24.07f, 13.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24.97f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
        }.build()
        return _Options32!!
    }

@Suppress("ObjectPropertyName")
private var _Options32: ImageVector? = null
