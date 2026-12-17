package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentOff24: ImageVector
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
                horizontalLineToRelative(3.94f)
                lineToRelative(3.78f, 3.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(22f, 14.75f)
                curveToRelative(0f, 1.1f, -0.55f, 2.08f, -1.4f, 2.67f)
                lineTo(6.18f, 3f)
                horizontalLineToRelative(12.57f)
                curveTo(20.55f, 3f, 22f, 4.46f, 22f, 6.25f)
                verticalLineToRelative(8.5f)
                close()
            }
        }.build()
        return _CommentOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentOff24: ImageVector? = null
