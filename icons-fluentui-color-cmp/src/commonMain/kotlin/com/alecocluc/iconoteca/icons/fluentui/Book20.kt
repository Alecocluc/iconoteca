package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Book20: ImageVector
    get() {
        if (_Book20 != null) {
            return _Book20!!
        }
        _Book20 = ImageVector.Builder(
            name = "Book20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 0.72f to Color(0xFF58AAFE), start = Offset(10f, 17f), end = Offset(10f, 15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 15f)
                horizontalLineTo(16f)
                reflectiveCurveToRelative(-0.5f, 0.5f, -0.5f, 1.5f)
                reflectiveCurveToRelative(0.5f, 1f, 0.5f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(8.14f, 4.99f), end = Offset(10.76f, 22.18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(8.76f, 3.49f), end = Offset(12.12f, 9.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _Book20!!
    }

@Suppress("ObjectPropertyName")
private var _Book20: ImageVector? = null
