package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.People48: ImageVector
    get() {
        if (_People48 != null) {
            return _People48!!
        }
        _People48 = ImageVector.Builder(
            name = "People48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(28.47f, 28.6f), end = Offset(32.78f, 40.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27.22f, 27f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(31f)
                reflectiveCurveToRelative(0f, 8f, 10.5f, 8f)
                horizontalLineTo(34f)
                curveToRelative(10.5f, 0f, 10.5f, -8f, 10.5f, -8f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 40.76f, 27f)
                horizontalLineTo(27.22f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.39f to Color(0xFF3B148A), 1f to Color(0x003B148A), center = Offset(20.8f, 33f), radius = 13.9466f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(27.22f, 27f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(31f)
                reflectiveCurveToRelative(0f, 8f, 10.5f, 8f)
                horizontalLineTo(34f)
                curveToRelative(10.5f, 0f, 10.5f, -8f, 10.5f, -8f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 40.76f, 27f)
                horizontalLineTo(27.22f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(9.18f, 28.86f), end = Offset(13.99f, 43.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 27f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 30.75f)
                verticalLineTo(32f)
                reflectiveCurveToRelative(0f, 9f, 13f, 9f)
                reflectiveCurveToRelative(13f, -9f, 13f, -9f)
                verticalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 27f)
                horizontalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(16f, 25.33f), end = Offset(22.75f, 48.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 27f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 30.75f)
                verticalLineTo(32f)
                reflectiveCurveToRelative(0f, 9f, 13f, 9f)
                reflectiveCurveToRelative(13f, -9f, 13f, -9f)
                verticalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 27f)
                horizontalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(30.85f, 13.6f), end = Offset(36.97f, 23.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(34f, 24f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(11.8f, 10.13f), end = Offset(19.96f, 23.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 24f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
        }.build()
        return _People48!!
    }

@Suppress("ObjectPropertyName")
private var _People48: ImageVector? = null
