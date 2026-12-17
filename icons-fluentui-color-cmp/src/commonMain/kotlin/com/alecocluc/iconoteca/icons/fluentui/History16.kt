package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.History16: ImageVector
    get() {
        if (_History16 != null) {
            return _History16!!
        }
        _History16 = ImageVector.Builder(
            name = "History16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF6D37CD), start = Offset(6.36f, 12.63f), end = Offset(14.59f, 8.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.7f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(7.5f)
                horizontalLineTo(9.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(2f, 2.71f), end = Offset(5.23f, 16.19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.95f, 3.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -4.46f, 5.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.48f, 0.21f)
                arcToRelative(6f, 6f, 0f, true, false, 1.94f, -5.32f)
                verticalLineToRelative(-0.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, 0.33f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(4.6f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 3.35f, -1.5f)
                close()
            }
        }.build()
        return _History16!!
    }

@Suppress("ObjectPropertyName")
private var _History16: ImageVector? = null
