package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Calendar20: ImageVector
    get() {
        if (_Calendar20 != null) {
            return _Calendar20!!
        }
        _Calendar20 = ImageVector.Builder(
            name = "Calendar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFFB3E0FF), start = Offset(12.53f, 18.35f), end = Offset(8.5f, 6.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00DCF8FF), 1f to Color(0xB2FF6CE8), start = Offset(11.5f, 10.5f), end = Offset(13.5f, 19.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(9.27f, 8.42f), end = Offset(10.91f, 18.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(9.27f, 8.42f), end = Offset(10.91f, 18.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 13f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(9.27f, 8.42f), end = Offset(10.91f, 18.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 13f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(9.27f, 8.42f), end = Offset(10.91f, 18.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(9.27f, 8.42f), end = Offset(10.91f, 18.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(3f, 3f), end = Offset(15.02f, -0.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _Calendar20!!
    }

@Suppress("ObjectPropertyName")
private var _Calendar20: ImageVector? = null
