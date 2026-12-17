package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CommentMultiple28: ImageVector
    get() {
        if (_CommentMultiple28 != null) {
            return _CommentMultiple28!!
        }
        _CommentMultiple28 = ImageVector.Builder(
            name = "CommentMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFCD3E1D)),
            ) {
                moveTo(4.5f, 6.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(12f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.75f, 5.75f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(9f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4.5f, 15f)
                verticalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-2.846f, -0.1547f), radius = 37.7779f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.69f, 25.87f)
                curveToRelative(0.18f, 0.09f, 0.37f, 0.13f, 0.56f, 0.13f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.26f, 0f, 0.52f, -0.08f, 0.74f, -0.25f)
                lineTo(13.04f, 22f)
                horizontalLineToRelative(6.71f)
                arcTo(3.26f, 3.26f, 0f, false, false, 23f, 18.75f)
                verticalLineToRelative(-9.5f)
                arcTo(3.26f, 3.26f, 0f, false, false, 19.75f, 6f)
                horizontalLineTo(5.25f)
                arcTo(3.26f, 3.26f, 0f, false, false, 2f, 9.25f)
                verticalLineToRelative(9.5f)
                arcTo(3.26f, 3.26f, 0f, false, false, 5.25f, 22f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 0.48f, 0.26f, 0.91f, 0.69f, 1.12f)
                close()
            }
        }.build()
        return _CommentMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple28: ImageVector? = null
