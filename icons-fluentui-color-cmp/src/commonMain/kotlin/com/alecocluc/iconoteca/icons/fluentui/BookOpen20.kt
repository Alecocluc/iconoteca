package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BookOpen20: ImageVector
    get() {
        if (_BookOpen20 != null) {
            return _BookOpen20!!
        }
        _BookOpen20 = ImageVector.Builder(
            name = "BookOpen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(5.11f, 5.62f), end = Offset(7.76f, 20.53f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 17f)
                curveToRelative(0.82f, 0f, 1.54f, -0.4f, 2f, -1f)
                lineToRelative(1f, -6f)
                lineToRelative(-1f, -5.5f)
                curveTo(9.54f, 3.9f, 8.82f, 3f, 8f, 3f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 0.91f to Color(0xFF2052CB), start = Offset(16.5f, 3.5f), end = Offset(13.25f, 20.54f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                verticalLineTo(4.5f)
                curveTo(10f, 4f, 11f, 3f, 12f, 3f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFF58AAFE), start = Offset(4f, 5.5f), end = Offset(18.51f, 11.05f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                lineToRelative(0.5f, 4.5f)
                lineToRelative(-0.5f, 4.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.23f to Color(0xFF9DEAFF), 0.85f to Color(0xFF4894FE), start = Offset(16.51f, 3.73f), end = Offset(5f, 8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.5f, 3.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 16f, 3f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(3.5f)
                close()
            }
        }.build()
        return _BookOpen20!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen20: ImageVector? = null
