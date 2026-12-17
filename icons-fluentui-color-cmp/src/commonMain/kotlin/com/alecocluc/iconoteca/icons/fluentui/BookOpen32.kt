package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BookOpen32: ImageVector
    get() {
        if (_BookOpen32 != null) {
            return _BookOpen32!!
        }
        _BookOpen32 = ImageVector.Builder(
            name = "BookOpen32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(7.18f, 8.49f), end = Offset(11.84f, 34.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(8f)
                curveToRelative(1.52f, 0f, 2.88f, 0.72f, 3.75f, 1.83f)
                lineTo(17f, 16f)
                lineToRelative(-1f, 10.17f)
                arcTo(4.74f, 4.74f, 0f, false, true, 12.25f, 28f)
                horizontalLineToRelative(-8f)
                curveTo(3.01f, 28f, 2f, 27f, 2f, 25.75f)
                verticalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(24.82f, 8.49f), end = Offset(20.16f, 34.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 6.25f)
                curveTo(30f, 5.01f, 29f, 4f, 27.75f, 4f)
                horizontalLineToRelative(-8f)
                curveToRelative(-1.52f, 0f, -2.88f, 0.72f, -3.75f, 1.83f)
                lineTo(15f, 16f)
                lineToRelative(1f, 10.17f)
                arcTo(4.74f, 4.74f, 0f, false, false, 19.75f, 28f)
                horizontalLineToRelative(8f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB6EFFF), 0.85f to Color(0xFF58AAFE), start = Offset(2.29f, 3.15f), end = Offset(38.98f, 18.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                lineToRelative(0.5f, 8.5f)
                lineToRelative(-0.5f, 8.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFF9DEAFF), 0.62f to Color(0xFF4894FE), start = Offset(27.25f, 5.38f), end = Offset(-0.78f, 10.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(28f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(17f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineTo(27f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _BookOpen32!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen32: ImageVector? = null
