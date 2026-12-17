package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DocumentText32: ImageVector
    get() {
        if (_DocumentText32 != null) {
            return _DocumentText32!!
        }
        _DocumentText32 = ImageVector.Builder(
            name = "DocumentText32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(20.4f, 2f), end = Offset(22.71f, 25.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(12f)
                lineToRelative(-7f, -3f)
                lineToRelative(-3f, -7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.36f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(27.9151f, 2.894f), radius = 17.438f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(17f, 2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(12f)
                lineToRelative(-7f, -3f)
                lineToRelative(-3f, -7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFFB3E0FF), start = Offset(21.98f, 6.17f), end = Offset(19.48f, 10.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 10f)
                verticalLineTo(2f)
                lineToRelative(10f, 10f)
                horizontalLineToRelative(-8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(22f, 29f), end = Offset(11.11f, 10.35f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(11f, 23f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                close()
                moveToRelative(-1f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, -5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _DocumentText32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentText32: ImageVector? = null
