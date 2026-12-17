package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Book32: ImageVector
    get() {
        if (_Book32 != null) {
            return _Book32!!
        }
        _Book32 = ImageVector.Builder(
            name = "Book32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 0.72f to Color(0xFF58AAFE), start = Offset(15.57f, 28.2f), end = Offset(15.57f, 25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 25f)
                horizontalLineToRelative(20.69f)
                reflectiveCurveToRelative(-0.69f, 0.4f, -0.69f, 2f)
                reflectiveCurveToRelative(0.69f, 2f, 0.69f, 2f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(12.59f, 7.24f), end = Offset(16.97f, 37.37f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 28f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(18.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(13.83f, 4.97f), end = Offset(20.92f, 15.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.75f, 6f)
                curveTo(9.78f, 6f, 9f, 6.78f, 9f, 7.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-2.5f)
                curveTo(23f, 6.78f, 22.22f, 6f, 21.25f, 6f)
                horizontalLineToRelative(-10.5f)
                close()
            }
        }.build()
        return _Book32!!
    }

@Suppress("ObjectPropertyName")
private var _Book32: ImageVector? = null
