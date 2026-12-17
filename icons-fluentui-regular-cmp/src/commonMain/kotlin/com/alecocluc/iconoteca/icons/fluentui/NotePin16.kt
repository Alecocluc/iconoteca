package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NotePin16: ImageVector
    get() {
        if (_NotePin16 != null) {
            return _NotePin16!!
        }
        _NotePin16 = ImageVector.Builder(
            name = "NotePin16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.61f, 1.46f)
                lineToRelative(1.93f, 1.93f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.4f, 2.4f)
                lineToRelative(-1.65f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.51f, 0.58f)
                lineToRelative(-0.38f, 1.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.65f, 0.38f)
                lineTo(3f, 7.71f)
                lineTo(1.7f, 9f)
                horizontalLineTo(1f)
                verticalLineToRelative(-0.7f)
                lineTo(2.3f, 7f)
                lineToRelative(-0.96f, -0.95f)
                arcToRelative(1f, 1f, 0f, false, true, 0.39f, -1.65f)
                lineToRelative(1.1f, -0.38f)
                arcToRelative(1f, 1f, 0f, false, false, 0.57f, -0.5f)
                lineToRelative(0.8f, -1.66f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.41f, -0.4f)
                close()
                moveTo(2f, 11.5f)
                verticalLineTo(9.93f)
                lineToRelative(0.95f, -0.96f)
                lineToRelative(0.05f, 0.05f)
                verticalLineToRelative(2.48f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 8f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9.46f)
                lineToRelative(-0.13f, -0.14f)
                lineTo(8.47f, 2f)
                horizontalLineToRelative(3.03f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(3.67f)
                curveToRelative(0f, 0.66f, -0.26f, 1.3f, -0.73f, 1.77f)
                lineToRelative(-3.33f, 3.33f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.77f, 0.73f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                close()
                moveToRelative(7f, 1.25f)
                curveToRelative(0.08f, -0.05f, 0.16f, -0.12f, 0.23f, -0.19f)
                lineToRelative(3.33f, -3.33f)
                lineToRelative(0.2f, -0.23f)
                horizontalLineTo(10.5f)
                curveTo(9.67f, 9f, 9f, 9.67f, 9f, 10.5f)
                verticalLineToRelative(2.25f)
                close()
            }
        }.build()
        return _NotePin16!!
    }

@Suppress("ObjectPropertyName")
private var _NotePin16: ImageVector? = null
