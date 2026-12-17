package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentBadge28: ImageVector
    get() {
        if (_CommentBadge28 != null) {
            return _CommentBadge28!!
        }
        _CommentBadge28 = ImageVector.Builder(
            name = "CommentBadge28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.54f, 3f)
                curveToRelative(-0.27f, 0.45f, -0.44f, 0.96f, -0.5f, 1.5f)
                horizontalLineTo(5.74f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(4.8f)
                curveToRelative(0f, 0.2f, 0.23f, 0.32f, 0.4f, 0.2f)
                lineToRelative(6.92f, -5f)
                horizontalLineToRelative(6.43f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(8.97f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, 1.5f, -0.5f)
                verticalLineToRelative(8.78f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 21f)
                horizontalLineToRelative(-5.94f)
                lineToRelative(-6.54f, 4.71f)
                curveTo(8.62f, 26.55f, 7f, 25.72f, 7f, 24.3f)
                verticalLineTo(21f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(14.79f)
                close()
                moveTo(24f, 2f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
            }
        }.build()
        return _CommentBadge28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBadge28: ImageVector? = null
