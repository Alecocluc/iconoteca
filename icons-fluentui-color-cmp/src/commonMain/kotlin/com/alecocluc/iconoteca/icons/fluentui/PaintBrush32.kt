package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PaintBrush32: ImageVector
    get() {
        if (_PaintBrush32 != null) {
            return _PaintBrush32!!
        }
        _PaintBrush32 = ImageVector.Builder(
            name = "PaintBrush32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.09f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), start = Offset(12f, -2.06f), end = Offset(18.9f, 20.03f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(12f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFAC80FF), 1f to Color(0xFF5750E2), start = Offset(6f, 10.38f), end = Offset(7.26f, 33.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 15.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.25f)
                curveTo(6f, 20.55f, 7.46f, 22f, 9.25f, 22f)
                horizontalLineTo(13f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(3.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(15.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5750E2), start = Offset(10.76f, 14.27f), end = Offset(10.9f, 16.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(17f, -0.22f), end = Offset(23.57f, 7.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(17f, -0.22f), end = Offset(23.57f, 7.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23f, 9f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                close()
            }
        }.build()
        return _PaintBrush32!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush32: ImageVector? = null
