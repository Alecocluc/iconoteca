package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentOff48: ImageVector
    get() {
        if (_CommentOff48 != null) {
            return _CommentOff48!!
        }
        _CommentOff48 = ImageVector.Builder(
            name = "CommentOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(34.23f, 36f)
                lineToRelative(7.64f, 7.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(1.87f, 1.88f)
                arcTo(7.23f, 7.23f, 0f, false, false, 4f, 13.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 4f, 3.25f, 7.25f, 7.25f, 7.25f)
                horizontalLineTo(12f)
                verticalLineToRelative(5.82f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.55f, 1.84f)
                lineTo(26.4f, 36f)
                horizontalLineToRelative(7.83f)
                close()
                moveToRelative(-2.5f, -2.5f)
                horizontalLineTo(25.6f)
                lineToRelative(-11.1f, 7.84f)
                verticalLineTo(33.5f)
                horizontalLineToRelative(-3.25f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.75f, -4.75f)
                verticalLineToRelative(-15.5f)
                curveToRelative(0f, -1.37f, 0.58f, -2.6f, 1.5f, -3.47f)
                lineTo(31.74f, 33.5f)
                close()
                moveTo(11.3f, 6f)
                lineToRelative(2.5f, 2.5f)
                horizontalLineToRelative(22.95f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.75f, 4.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -3.02f, 4.43f)
                lineToRelative(1.87f, 1.87f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, 3.65f, -6.3f)
                verticalLineToRelative(-15.5f)
                curveToRelative(0f, -4f, -3.25f, -7.25f, -7.25f, -7.25f)
                horizontalLineTo(11.3f)
                close()
            }
        }.build()
        return _CommentOff48!!
    }

@Suppress("ObjectPropertyName")
private var _CommentOff48: ImageVector? = null
