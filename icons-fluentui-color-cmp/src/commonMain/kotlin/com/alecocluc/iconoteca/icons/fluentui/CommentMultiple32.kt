package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CommentMultiple32: ImageVector
    get() {
        if (_CommentMultiple32 != null) {
            return _CommentMultiple32!!
        }
        _CommentMultiple32 = ImageVector.Builder(
            name = "CommentMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFCD3E1D)),
            ) {
                moveTo(6.5f, 8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 11f, 3.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(11f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 17f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-2.3f, -0.08f), radius = 42.5349f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 11.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 7f)
                horizontalLineToRelative(14f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-4.89f)
                lineToRelative(-6.2f, 4.7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 28.5f)
                verticalLineTo(25f)
                horizontalLineToRelative(-0.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 20.5f)
                verticalLineToRelative(-9f)
                close()
            }
        }.build()
        return _CommentMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple32: ImageVector? = null
