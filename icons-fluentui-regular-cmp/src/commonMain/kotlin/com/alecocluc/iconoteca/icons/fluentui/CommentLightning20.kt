package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentLightning20: ImageVector
    get() {
        if (_CommentLightning20 != null) {
            return _CommentLightning20!!
        }
        _CommentLightning20 = ImageVector.Builder(
            name = "CommentLightning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.61f, 7f)
                curveToRelative(0.33f, 0f, 0.56f, 0.3f, 0.49f, 0.62f)
                lineToRelative(-0.44f, 1.74f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.66f)
                lineToRelative(0.56f, -1.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineToRelative(-3.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                horizontalLineToRelative(1.11f)
                close()
                moveToRelative(-1.28f, -4f)
                lineToRelative(-0.41f, 1f)
                horizontalLineTo(4.6f)
                curveTo(3.7f, 4f, 3f, 4.71f, 3f, 5.57f)
                verticalLineToRelative(6.7f)
                curveToRelative(0f, 0.86f, 0.7f, 1.57f, 1.6f, 1.57f)
                horizontalLineToRelative(1.6f)
                verticalLineTo(17f)
                lineToRelative(4.28f, -3.16f)
                horizontalLineToRelative(4.92f)
                curveToRelative(0.9f, 0f, 1.6f, -0.71f, 1.6f, -1.56f)
                verticalLineTo(7.94f)
                lineTo(18f, 7f)
                verticalLineToRelative(5.28f)
                arcToRelative(2.58f, 2.58f, 0f, false, true, -2.6f, 2.56f)
                horizontalLineToRelative(-4.59f)
                lineTo(6.8f, 17.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -0.2f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -0.2f, -0.59f)
                verticalLineToRelative(-2.17f)
                horizontalLineToRelative(-0.6f)
                arcTo(2.58f, 2.58f, 0f, false, true, 2f, 12.28f)
                verticalLineTo(5.57f)
                arcTo(2.58f, 2.58f, 0f, false, true, 4.6f, 3f)
                horizontalLineToRelative(6.73f)
                close()
            }
        }.build()
        return _CommentLightning20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentLightning20: ImageVector? = null
