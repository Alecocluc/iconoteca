package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DocumentText48: ImageVector
    get() {
        if (_DocumentText48 != null) {
            return _DocumentText48!!
        }
        _DocumentText48 = ImageVector.Builder(
            name = "DocumentText48",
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
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(33f, 43.3f), end = Offset(17.47f, 15.8f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(16.25f, 23f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-15.5f)
                close()
                moveTo(15f, 30.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-15.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(16.25f, 35f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-15.5f)
                close()
            }
        }.build()
        return _DocumentText48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentText48: ImageVector? = null
