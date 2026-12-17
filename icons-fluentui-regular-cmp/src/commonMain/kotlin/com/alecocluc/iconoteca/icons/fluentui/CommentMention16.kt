package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMention16: ImageVector
    get() {
        if (_CommentMention16 != null) {
            return _CommentMention16!!
        }
        _CommentMention16 = ImageVector.Builder(
            name = "CommentMention16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcTo(4.5f, 4.5f, 0f, true, true, 16f, 4.5f)
                verticalLineToRelative(0.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.17f, 1.03f)
                curveToRelative(-0.4f, 0.44f, -0.96f, 0.72f, -1.58f, 0.72f)
                curveTo(10.01f, 7f, 9f, 5.88f, 9f, 4.5f)
                reflectiveCurveTo(10f, 2f, 11.25f, 2f)
                curveToRelative(0.46f, 0f, 0.9f, 0.16f, 1.26f, 0.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.99f, 0.07f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 11.5f, 1f)
                close()
                moveToRelative(-0.25f, 5f)
                curveToRelative(0.6f, 0f, 1.25f, -0.57f, 1.25f, -1.5f)
                reflectiveCurveTo(11.84f, 3f, 11.25f, 3f)
                curveToRelative(-0.6f, 0f, -1.25f, 0.57f, -1.25f, 1.5f)
                reflectiveCurveTo(10.66f, 6f, 11.25f, 6f)
                close()
                moveTo(14f, 8f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.17f, 0f, 0.34f, -0.02f, 0.5f, -0.05f)
                verticalLineTo(9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(8.69f)
                lineToRelative(-3.06f, 2.68f)
                arcTo(0.98f, 0.98f, 0f, false, true, 4f, 13.94f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(3.1f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.9f)
                lineTo(8.31f, 11f)
                horizontalLineToRelative(4.19f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _CommentMention16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMention16: ImageVector? = null
