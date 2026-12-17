package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentEdit24: ImageVector
    get() {
        if (_CommentEdit24 != null) {
            return _CommentEdit24!!
        }
        _CommentEdit24 = ImageVector.Builder(
            name = "CommentEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.25f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(13.5f)
                curveTo(20.55f, 3f, 22f, 4.46f, 22f, 6.25f)
                verticalLineToRelative(4.67f)
                arcToRelative(3.29f, 3.29f, 0f, false, false, -4.6f, 0.04f)
                lineToRelative(-5.91f, 5.9f)
                curveToRelative(-0.47f, 0.48f, -0.8f, 1.07f, -0.97f, 1.72f)
                lineToRelative(-0.4f, 1.58f)
                lineTo(8f, 21.75f)
                curveToRelative(-0.82f, 0.62f, -2f, 0.03f, -2f, -1f)
                verticalLineTo(18f)
                horizontalLineToRelative(-0.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 14.75f)
                verticalLineToRelative(-8.5f)
                close()
                moveToRelative(16.1f, 5.42f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _CommentEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentEdit24: ImageVector? = null
