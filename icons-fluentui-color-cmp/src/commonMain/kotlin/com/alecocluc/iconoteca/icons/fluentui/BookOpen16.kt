package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BookOpen16: ImageVector
    get() {
        if (_BookOpen16 != null) {
            return _BookOpen16!!
        }
        _BookOpen16 = ImageVector.Builder(
            name = "BookOpen16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(3.7f, 4.25f), end = Offset(5.94f, 17.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 3.75f)
                curveTo(1f, 2.78f, 1.78f, 2f, 2.75f, 2f)
                horizontalLineTo(6f)
                curveToRelative(0.79f, 0f, 1.5f, 0.33f, 2f, 0.86f)
                lineTo(8.81f, 8f)
                lineTo(8f, 13.14f)
                curveToRelative(-0.5f, 0.53f, -1.21f, 0.86f, -2f, 0.86f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 14f, 1f, 13.22f, 1f, 12.25f)
                verticalLineToRelative(-8.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 0.91f to Color(0xFF2052CB), start = Offset(13.54f, 2.43f), end = Offset(11.07f, 17.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 3.75f)
                curveTo(15f, 2.78f, 14.22f, 2f, 13.25f, 2f)
                horizontalLineTo(10f)
                curveToRelative(-0.79f, 0f, -1.5f, 0.33f, -2f, 0.86f)
                lineTo(7.19f, 8f)
                lineTo(8f, 13.14f)
                curveToRelative(0.5f, 0.53f, 1.21f, 0.86f, 2f, 0.86f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB6EFFF), 0.85f to Color(0xFF58AAFE), start = Offset(1.14f, 1.58f), end = Offset(19.49f, 9.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                lineToRelative(0.27f, 4f)
                lineTo(8f, 11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFF9DEAFF), 0.62f to Color(0xFF4894FE), start = Offset(13.63f, 2.69f), end = Offset(-0.39f, 5.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-10f)
                close()
            }
        }.build()
        return _BookOpen16!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen16: ImageVector? = null
