package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BookOpen28: ImageVector
    get() {
        if (_BookOpen28 != null) {
            return _BookOpen28!!
        }
        _BookOpen28 = ImageVector.Builder(
            name = "BookOpen28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(6.49f, 7.74f), end = Offset(10.23f, 29.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 5.5f)
                curveToRelative(-0.64f, -0.65f, -1.52f, -1.5f, -2.5f, -1.5f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.98f, 0f, 1.86f, -0.4f, 2.5f, -1.05f)
                lineTo(15f, 14f)
                lineToRelative(-1f, -8.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(21.51f, 7.74f), end = Offset(17.77f, 29.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 5.5f)
                curveToRelative(0.64f, -0.65f, 1.52f, -1.5f, 2.5f, -1.5f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.98f, 0f, -1.86f, -0.4f, -2.5f, -1.05f)
                lineTo(13f, 14f)
                lineToRelative(1f, -8.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB6EFFF), 0.85f to Color(0xFF58AAFE), start = Offset(2f, 3.29f), end = Offset(33.69f, 17.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                lineToRelative(0.5f, 4.5f)
                lineToRelative(-0.5f, 10.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFF9DEAFF), 0.62f to Color(0xFF4894FE), start = Offset(23.84f, 5.16f), end = Offset(-0.6f, 10.16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24.5f, 4.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 24f, 4f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _BookOpen28!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen28: ImageVector? = null
