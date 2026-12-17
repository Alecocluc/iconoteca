package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CommentMultiple20: ImageVector
    get() {
        if (_CommentMultiple20 != null) {
            return _CommentMultiple20!!
        }
        _CommentMultiple20 = ImageVector.Builder(
            name = "CommentMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFCD3E1D)),
            ) {
                moveTo(4f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(7f)
                arcTo(4.5f, 4.5f, 0f, false, true, 18f, 7.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4f, 9.5f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-1.2296f, 0.9978f), radius = 24.8346f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 5f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 7.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(9.06f)
                lineToRelative(-2.47f, 1.8f)
                arcTo(1f, 1f, 0f, false, true, 5f, 17f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _CommentMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple20: ImageVector? = null
