package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentArrowLeft28: ImageVector
    get() {
        if (_CommentArrowLeft28 != null) {
            return _CommentArrowLeft28!!
        }
        _CommentArrowLeft28 = ImageVector.Builder(
            name = "CommentArrowLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 14f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, 13f)
                close()
                moveToRelative(4f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6.8f)
                lineToRelative(2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                curveToRelative(0f, 0.13f, 0.05f, 0.26f, 0.15f, 0.35f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(17.71f, 8f)
                horizontalLineToRelative(6.79f)
                close()
                moveToRelative(0f, 9.25f)
                verticalLineToRelative(-3.4f)
                arcTo(7.54f, 7.54f, 0f, false, false, 26f, 12.6f)
                verticalLineToRelative(4.65f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 21f)
                horizontalLineToRelative(-5.94f)
                lineToRelative(-6.54f, 4.71f)
                curveTo(8.62f, 26.55f, 7f, 25.72f, 7f, 24.3f)
                verticalLineTo(21f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(8.75f)
                curveToRelative(-0.35f, 0.46f, -0.64f, 0.96f, -0.88f, 1.5f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(4.8f)
                curveToRelative(0f, 0.2f, 0.23f, 0.32f, 0.4f, 0.2f)
                lineToRelative(6.92f, -5f)
                horizontalLineToRelative(6.43f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                close()
            }
        }.build()
        return _CommentArrowLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentArrowLeft28: ImageVector? = null
