package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BookOpen24: ImageVector
    get() {
        if (_BookOpen24 != null) {
            return _BookOpen24!!
        }
        _BookOpen24 = ImageVector.Builder(
            name = "BookOpen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 0.91f to Color(0xFF2052CB), start = Offset(3.88f, 4.57f), end = Offset(7.29f, 24.16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                curveToRelative(0.77f, 0f, 2f, 1f, 2f, 2f)
                lineToRelative(1f, 6.5f)
                lineToRelative(-1f, 6.74f)
                curveToRelative(-0.53f, 0.47f, -1.23f, 0.76f, -2f, 0.76f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 0.91f to Color(0xFF2052CB), start = Offset(20.13f, 4.57f), end = Offset(16.71f, 24.16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.77f, 0f, -2f, 1f, -2f, 2f)
                lineToRelative(-1f, 6.5f)
                lineToRelative(1f, 6.74f)
                curveToRelative(0.53f, 0.47f, 1.23f, 0.76f, 2f, 0.76f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB6EFFF), 0.85f to Color(0xFF58AAFE), start = Offset(2.29f, 3.44f), end = Offset(27.66f, 15.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                lineToRelative(0.55f, 5.5f)
                lineToRelative(-0.55f, 5.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFF9DEAFF), 0.62f to Color(0xFF4894FE), start = Offset(19.97f, 4.91f), end = Offset(0.23f, 9.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _BookOpen24!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen24: ImageVector? = null
