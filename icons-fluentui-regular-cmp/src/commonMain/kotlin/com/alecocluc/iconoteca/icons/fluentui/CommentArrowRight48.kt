package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentArrowRight48: ImageVector
    get() {
        if (_CommentArrowRight48 != null) {
            return _CommentArrowRight48!!
        }
        _CommentArrowRight48 = ImageVector.Builder(
            name = "CommentArrowRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(46f, 13f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-9.7f, -5.7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(3.29f, 3.3f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(11.59f)
                lineToRelative(-3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                close()
                moveToRelative(5.2f, 21.45f)
                verticalLineToRelative(-4.49f)
                curveToRelative(0.9f, -0.52f, 1.75f, -1.16f, 2.5f, -1.88f)
                verticalLineToRelative(6.37f)
                curveToRelative(0f, 4f, -3.25f, 7.25f, -7.25f, 7.25f)
                horizontalLineTo(26.4f)
                lineToRelative(-10.85f, 7.66f)
                arcTo(2.25f, 2.25f, 0f, false, true, 12f, 41.82f)
                verticalLineTo(36f)
                horizontalLineToRelative(-0.75f)
                curveTo(7.25f, 36f, 4f, 32.75f, 4f, 28.75f)
                verticalLineToRelative(-15.5f)
                curveTo(4f, 9.25f, 7.25f, 6f, 11.25f, 6f)
                horizontalLineToRelative(12.8f)
                curveToRelative(-0.5f, 0.78f, -0.92f, 1.62f, -1.25f, 2.5f)
                horizontalLineTo(11.25f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -4.75f, 4.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, 4.75f)
                horizontalLineToRelative(3.25f)
                verticalLineToRelative(7.84f)
                lineToRelative(11.1f, -7.84f)
                horizontalLineToRelative(11.15f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, -4.75f)
                close()
            }
        }.build()
        return _CommentArrowRight48!!
    }

@Suppress("ObjectPropertyName")
private var _CommentArrowRight48: ImageVector? = null
