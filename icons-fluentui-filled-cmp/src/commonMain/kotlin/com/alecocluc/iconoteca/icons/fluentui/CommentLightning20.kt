package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentLightning20: ImageVector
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
                moveToRelative(-0.64f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.38f, -2.08f)
                lineTo(11.33f, 3f)
                horizontalLineTo(4.6f)
                arcTo(2.58f, 2.58f, 0f, false, false, 2f, 5.57f)
                verticalLineToRelative(6.7f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, 2.6f, 2.57f)
                horizontalLineToRelative(0.6f)
                verticalLineToRelative(2.17f)
                curveToRelative(0f, 0.22f, 0.07f, 0.42f, 0.2f, 0.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0.2f)
                lineToRelative(4.01f, -2.97f)
                horizontalLineToRelative(4.59f)
                curveToRelative(1.44f, 0f, 2.6f, -1.15f, 2.6f, -2.56f)
                verticalLineTo(7f)
                lineToRelative(-3.83f, 3.58f)
                curveToRelative(-1.1f, 1.02f, -2.84f, -0.01f, -2.48f, -1.46f)
                lineTo(11.97f, 8f)
                close()
            }
        }.build()
        return _CommentLightning20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentLightning20: ImageVector? = null
