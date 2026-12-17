package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PaintBrush28: ImageVector
    get() {
        if (_PaintBrush28 != null) {
            return _PaintBrush28!!
        }
        _PaintBrush28 = ImageVector.Builder(
            name = "PaintBrush28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.09f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), start = Offset(10.8f, -1.75f), end = Offset(17.94f, 18.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                verticalLineTo(2.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFAC80FF), 1f to Color(0xFF5750E2), start = Offset(6f, 9.77f), end = Offset(7.08f, 29.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 14f)
                verticalLineToRelative(2.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 19f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineTo(19f)
                horizontalLineToRelative(2.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 16.25f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5750E2), start = Offset(9.8f, 13.2f), end = Offset(9.9f, 14.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(6f)
                verticalLineTo(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(15.5f, 0.06f), end = Offset(21.37f, 6.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.25f, 7f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(2f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(15.5f, 0.06f), end = Offset(21.37f, 6.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 8.25f)
                verticalLineTo(2f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _PaintBrush28!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush28: ImageVector? = null
