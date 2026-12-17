package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentCheckmark48: ImageVector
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
                arcToRelative(11f, 11f, 0f, true, false, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, false, 22f, 0f)
                close()
                moveToRelative(-4.3f, -4.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-8f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(3.3f, 3.29f)
                lineToRelative(7.3f, -7.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
                moveToRelative(-0.2f, 20.45f)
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
        return _CommentCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _CommentCheckmark48: ImageVector? = null
