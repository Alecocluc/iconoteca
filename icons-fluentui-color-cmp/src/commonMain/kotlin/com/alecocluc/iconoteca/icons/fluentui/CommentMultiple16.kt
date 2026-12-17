package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CommentMultiple16: ImageVector
    get() {
        if (_CommentMultiple16 != null) {
            return _CommentMultiple16!!
        }
        _CommentMultiple16 = ImageVector.Builder(
            name = "CommentMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFCD3E1D)),
            ) {
                moveTo(3f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 6.5f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-1.7704f, 0.6229f), radius = 21.1415f, tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7.07f)
                lineTo(4.6f, 14.8f)
                arcTo(1f, 1f, 0f, false, true, 3f, 14f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _CommentMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple16: ImageVector? = null
