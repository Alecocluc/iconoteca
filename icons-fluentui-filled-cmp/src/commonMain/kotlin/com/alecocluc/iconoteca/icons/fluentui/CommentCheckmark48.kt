package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentCheckmark48: ImageVector
    get() {
        if (_CommentCheckmark48 != null) {
            return _CommentCheckmark48!!
        }
        _CommentCheckmark48 = ImageVector.Builder(
            name = "CommentCheckmark48",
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
                moveToRelative(-4.3f, -4.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(33f, 15.58f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(8f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveTo(35f, 26f)
                curveToRelative(3.5f, 0f, 6.66f, -1.38f, 9f, -3.62f)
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
                arcTo(13f, 13f, 0f, false, false, 35f, 26f)
                close()
            }
        }.build()
        return _CommentCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _CommentCheckmark48: ImageVector? = null
