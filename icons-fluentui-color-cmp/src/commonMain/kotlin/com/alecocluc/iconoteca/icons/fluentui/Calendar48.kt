package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Calendar48: ImageVector
    get() {
        if (_Calendar48 != null) {
            return _Calendar48!!
        }
        _Calendar48 = ImageVector.Builder(
            name = "Calendar48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFFB3E0FF), start = Offset(30.5f, 45.32f), end = Offset(20.97f, 16.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(42f, 35.75f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineTo(16f)
                lineToRelative(18f, -1f)
                lineToRelative(18f, 1f)
                verticalLineToRelative(19.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00DCF8FF), 1f to Color(0xB2FF6CE8), start = Offset(27.86f, 26.05f), end = Offset(32.56f, 48.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(42f, 35.75f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineTo(16f)
                lineToRelative(18f, -1f)
                lineToRelative(18f, 1f)
                verticalLineToRelative(19.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(22f, 19.5f), end = Offset(26.04f, 45.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.5f, 26f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(11f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(6f, 2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveTo(18f, 31.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(6f, 2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(6f, 6f), end = Offset(36.74f, -3.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(-3.75f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
            }
        }.build()
        return _Calendar48!!
    }

@Suppress("ObjectPropertyName")
private var _Calendar48: ImageVector? = null
