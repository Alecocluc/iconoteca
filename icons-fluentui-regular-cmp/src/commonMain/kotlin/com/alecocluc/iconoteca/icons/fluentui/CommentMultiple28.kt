package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMultiple28: ImageVector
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
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5f)
                horizontalLineToRelative(14.75f)
                curveTo(22.1f, 5f, 24f, 6.9f, 24f, 9.25f)
                verticalLineToRelative(9.74f)
                curveToRelative(0.9f, -0.57f, 1.5f, -1.59f, 1.5f, -2.74f)
                verticalLineToRelative(-7f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.75f, -5.75f)
                horizontalLineToRelative(-12f)
                curveToRelative(-1.15f, 0f, -2.17f, 0.6f, -2.74f, 1.5f)
                close()
                moveTo(6.7f, 25.88f)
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
                moveTo(3.5f, 9.25f)
                curveToRelative(0f, -0.96f, 0.79f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.96f, 0f, 1.75f, 0.79f, 1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.96f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-7.21f)
                lineTo(7.5f, 24.25f)
                verticalLineTo(20.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.96f, 0f, -1.75f, -0.79f, -1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _CommentMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple28: ImageVector? = null
