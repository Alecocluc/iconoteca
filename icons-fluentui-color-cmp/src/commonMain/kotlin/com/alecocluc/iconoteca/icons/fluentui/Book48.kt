package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Book48: ImageVector
    get() {
        if (_Book48 != null) {
            return _Book48!!
        }
        _Book48 = ImageVector.Builder(
            name = "Book48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 0.72f to Color(0xFF58AAFE), start = Offset(23.87f, 41.8f), end = Offset(23.87f, 37f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 37f)
                horizontalLineToRelative(29.5f)
                reflectiveCurveToRelative(-0.5f, 0.6f, -0.5f, 3f)
                reflectiveCurveToRelative(0.5f, 3f, 0.5f, 3f)
                horizontalLineTo(15f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(19.04f, 11.48f), end = Offset(25.2f, 54.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.25f, 4f)
                arcTo(6.25f, 6.25f, 0f, false, false, 8f, 10.25f)
                verticalLineToRelative(27.5f)
                curveTo(8f, 41.2f, 10.8f, 44f, 14.25f, 44f)
                horizontalLineToRelative(24.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-24.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.68f, -3f)
                horizontalLineToRelative(27.18f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-26f)
                curveTo(40f, 6.8f, 37.2f, 4f, 33.75f, 4f)
                horizontalLineToRelative(-19.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(20.9f, 8.46f), end = Offset(31.71f, 23.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.25f, 10f)
                curveTo(15.01f, 10f, 14f, 11f, 14f, 12.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-15.5f)
                close()
            }
        }.build()
        return _Book48!!
    }

@Suppress("ObjectPropertyName")
private var _Book48: ImageVector? = null
