package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Receipt32: ImageVector
    get() {
        if (_Receipt32 != null) {
            return _Receipt32!!
        }
        _Receipt32 = ImageVector.Builder(
            name = "Receipt32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFE8401), 1f to Color(0xFFCA6407), start = Offset(29f, 23f), end = Offset(20.57f, 25.19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 19f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(20f)
                verticalLineTo(19f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE06B), 0.64f to Color(0xFFFFB357), 1f to Color(0xFFFF921F), start = Offset(6.64f, 3.93f), end = Offset(15.14f, 28.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(13.5f)
                curveTo(21.55f, 3f, 23f, 4.46f, 23f, 6.25f)
                verticalLineTo(29f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(6f, 9f), end = Offset(20f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(6f, 9f), end = Offset(20f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(6f, 9f), end = Offset(20f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Receipt32!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt32: ImageVector? = null
