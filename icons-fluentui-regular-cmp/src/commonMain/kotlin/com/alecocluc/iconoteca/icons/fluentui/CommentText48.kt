package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentText48: ImageVector
    get() {
        if (_CommentText48 != null) {
            return _CommentText48!!
        }
        _CommentText48 = ImageVector.Builder(
            name = "CommentText48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 13.25f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.75f, -4.75f)
                horizontalLineToRelative(25.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.75f, 4.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.75f, 4.75f)
                horizontalLineTo(25.6f)
                lineToRelative(-11.1f, 7.84f)
                verticalLineTo(33.5f)
                horizontalLineToRelative(-3.25f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.75f, -4.75f)
                verticalLineToRelative(-15.5f)
                close()
                moveTo(11.25f, 6f)
                curveTo(7.25f, 6f, 4f, 9.25f, 4f, 13.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 4f, 3.25f, 7.25f, 7.25f, 7.25f)
                horizontalLineTo(12f)
                verticalLineToRelative(5.82f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.55f, 1.84f)
                lineTo(26.4f, 36f)
                horizontalLineToRelative(10.35f)
                curveToRelative(4f, 0f, 7.25f, -3.25f, 7.25f, -7.25f)
                verticalLineToRelative(-15.5f)
                curveToRelative(0f, -4f, -3.25f, -7.25f, -7.25f, -7.25f)
                horizontalLineToRelative(-25.5f)
                close()
                moveToRelative(11f, 17.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                close()
                moveToRelative(-5.5f, -2.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                close()
                moveToRelative(-4.5f, 5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-14.5f)
                close()
                moveToRelative(20f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _CommentText48!!
    }

@Suppress("ObjectPropertyName")
private var _CommentText48: ImageVector? = null
