package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Book16: ImageVector
    get() {
        if (_Book16 != null) {
            return _Book16!!
        }
        _Book16 = ImageVector.Builder(
            name = "Book16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 0.72f to Color(0xFF58AAFE), start = Offset(9.5f, 14f), end = Offset(9.5f, 12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 12.5f)
                horizontalLineToRelative(9.31f)
                reflectiveCurveToRelative(-0.31f, 0.5f, -0.31f, 1f)
                reflectiveCurveToRelative(0.31f, 1f, 0.31f, 1f)
                horizontalLineTo(5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3.5f, 13f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(6.45f, 3.62f), end = Offset(8.85f, 18.62f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(7.07f, 2.49f), end = Offset(10.78f, 7.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Book16!!
    }

@Suppress("ObjectPropertyName")
private var _Book16: ImageVector? = null
