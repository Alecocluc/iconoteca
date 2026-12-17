package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentArrowLeft28: ImageVector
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
                moveToRelative(-4f, 7f)
                curveToRelative(2.17f, 0f, 4.13f, -0.92f, 5.5f, -2.4f)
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
                arcToRelative(7.5f, 7.5f, 0f, false, false, 6f, 12f)
                close()
            }
        }.build()
        return _CommentArrowLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentArrowLeft28: ImageVector? = null
