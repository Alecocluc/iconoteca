package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PaintBrush24: ImageVector
    get() {
        if (_PaintBrush24 != null) {
            return _PaintBrush24!!
        }
        _PaintBrush24 = ImageVector.Builder(
            name = "PaintBrush24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.09f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), start = Offset(9.2f, -1.28f), end = Offset(15.45f, 16.05f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(9.75f)
                horizontalLineToRelative(14f)
                verticalLineTo(2.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFAC80FF), 1f to Color(0xFF5750E2), start = Offset(5f, 8.47f), end = Offset(5.86f, 24.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 12f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(10f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(12f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5750E2), start = Offset(8.33f, 11.2f), end = Offset(8.44f, 12.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(5f)
                verticalLineTo(12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(12.5f, 0.61f), end = Offset(16.55f, 5.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 5.25f)
                verticalLineTo(2f)
                horizontalLineTo(14f)
                verticalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(12.5f, 0.61f), end = Offset(16.55f, 5.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 6.25f)
                verticalLineTo(2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
            }
        }.build()
        return _PaintBrush24!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush24: ImageVector? = null
