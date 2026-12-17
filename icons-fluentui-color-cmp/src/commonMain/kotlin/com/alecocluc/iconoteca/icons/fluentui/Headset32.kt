package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headset32: ImageVector
    get() {
        if (_Headset32 != null) {
            return _Headset32!!
        }
        _Headset32 = ImageVector.Builder(
            name = "Headset32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9CA5AD), 1f to Color(0xFF70777D), start = Offset(13.58f, 26.83f), end = Offset(12.23f, 20.48f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(7f, 21f)
                lineToRelative(1f, 1f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(6.83f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 2f)
                horizontalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                lineToRelative(1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF383B3D), 1f to Color(0xFF70777D), start = Offset(18.25f, 29.25f), end = Offset(13.17f, 26.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 27f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(-1.14f, 2f), end = Offset(0.84f, 11.4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                arcToRelative(10f, 10f, 0f, false, false, -20f, 0f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(16f, 12f), end = Offset(16f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 22f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                verticalLineToRelative(10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(16f, 12f), end = Offset(16f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 12f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                curveToRelative(0.73f, 0f, 1.41f, -0.2f, 2f, -0.54f)
                verticalLineTo(12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(16f, 12f), end = Offset(15.73f, 21.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 12f)
                horizontalLineTo(6f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(2f)
                verticalLineTo(12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(16f, 12f), end = Offset(15.73f, 21.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 21.46f)
                arcTo(4f, 4f, 0f, false, false, 26f, 18f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(9.46f)
                close()
            }
        }.build()
        return _Headset32!!
    }

@Suppress("ObjectPropertyName")
private var _Headset32: ImageVector? = null
