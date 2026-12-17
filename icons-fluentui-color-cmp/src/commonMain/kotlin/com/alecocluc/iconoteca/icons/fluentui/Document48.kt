package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Document48: ImageVector
    get() {
        if (_Document48 != null) {
            return _Document48!!
        }
        _Document48 = ImageVector.Builder(
            name = "Document48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(30.4f, 4f), end = Offset(33.48f, 36.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 43f)
                horizontalLineToRelative(26f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(18f)
                lineToRelative(-10f, -4f)
                lineToRelative(-4f, -10f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(33f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.36f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(41.33f, 5.22f), radius = 24.7968f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(11f, 43f)
                horizontalLineToRelative(26f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(18f)
                lineToRelative(-10f, -4f)
                lineToRelative(-4f, -10f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(33f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFFB3E0FF), start = Offset(32.98f, 9.83f), end = Offset(29.48f, 15.67f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 15f)
                verticalLineTo(4f)
                lineToRelative(14f, 14f)
                horizontalLineTo(29f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
            }
        }.build()
        return _Document48!!
    }

@Suppress("ObjectPropertyName")
private var _Document48: ImageVector? = null
