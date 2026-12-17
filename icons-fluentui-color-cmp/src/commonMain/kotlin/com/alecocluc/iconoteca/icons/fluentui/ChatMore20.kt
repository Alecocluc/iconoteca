package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChatMore20: ImageVector
    get() {
        if (_ChatMore20 != null) {
            return _ChatMore20!!
        }
        _ChatMore20 = ImageVector.Builder(
            name = "ChatMore20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(2.57f, 5f), end = Offset(16.54f, 28.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, -3.61f, 15.14f)
                lineToRelative(-0.12f, -0.07f)
                lineToRelative(-3.65f, 0.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.45f)
                verticalLineToRelative(-0.08f)
                lineToRelative(0.01f, -0.08f)
                lineToRelative(0.92f, -3.64f)
                lineToRelative(-0.07f, -0.12f)
                arcToRelative(7.95f, 7.95f, 0f, false, true, -0.83f, -2.9f)
                lineToRelative(-0.02f, -0.37f)
                lineTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(7.52f, 8.07f), end = Offset(7.97f, 12.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 11f)
                horizontalLineTo(7.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.09f)
                close()
                moveToRelative(2f, -3f)
                horizontalLineTo(7.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.09f)
                close()
            }
        }.build()
        return _ChatMore20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMore20: ImageVector? = null
