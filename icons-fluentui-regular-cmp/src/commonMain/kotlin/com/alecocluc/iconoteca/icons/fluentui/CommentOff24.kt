package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentOff24: ImageVector
    get() {
        if (_CommentOff24 != null) {
            return _CommentOff24!!
        }
        _CommentOff24 = ImageVector.Builder(
            name = "CommentOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.7f, 0.7f)
                arcTo(3.24f, 3.24f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(8.5f)
                curveTo(2f, 16.55f, 3.46f, 18f, 5.25f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2f, 1f)
                lineTo(13f, 18f)
                horizontalLineToRelative(3.93f)
                lineToRelative(3.78f, 3.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(15.44f, 16.5f)
                horizontalLineTo(12.5f)
                lineTo(7.5f, 20.25f)
                verticalLineTo(16.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.47f, 0.18f, -0.9f, 0.48f, -1.2f)
                lineTo(15.44f, 16.5f)
                close()
                moveToRelative(5.06f, -1.75f)
                curveToRelative(0f, 0.7f, -0.4f, 1.3f, -1f, 1.58f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 1.4f, -2.68f)
                verticalLineToRelative(-8.5f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(6.18f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(11.07f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                close()
            }
        }.build()
        return _CommentOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentOff24: ImageVector? = null
