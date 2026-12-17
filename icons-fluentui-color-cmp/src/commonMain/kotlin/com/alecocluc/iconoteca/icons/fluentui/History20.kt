package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.History20: ImageVector
    get() {
        if (_History20 != null) {
            return _History20!!
        }
        _History20 = ImageVector.Builder(
            name = "History20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF6D37CD), start = Offset(8.16f, 16.45f), end = Offset(20.09f, 11.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(2f, 2.94f), end = Offset(6.29f, 20.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.03f, 5.5f)
                arcTo(6f, 6f, 0f, true, true, 4f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 2.5f, -5.8f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-0.97f)
                close()
            }
        }.build()
        return _History20!!
    }

@Suppress("ObjectPropertyName")
private var _History20: ImageVector? = null
