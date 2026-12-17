package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Receipt20: ImageVector
    get() {
        if (_Receipt20 != null) {
            return _Receipt20!!
        }
        _Receipt20 = ImageVector.Builder(
            name = "Receipt20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE06B), 0.64f to Color(0xFFFFB357), 1f to Color(0xFFFF921F), start = Offset(5f, 3.5f), end = Offset(9.5f, 17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(9f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(5f, 6f), end = Offset(12f, 12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(5f, 6f), end = Offset(12f, 12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(5f, 6f), end = Offset(12f, 12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 12.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFE8401), 1f to Color(0xFFCA6407), start = Offset(17f, 14f), end = Offset(14.09f, 14.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Receipt20!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt20: ImageVector? = null
