package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NotePin16: ImageVector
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
                lineToRelative(0.44f, 0.43f)
                curveToRelative(0.94f, 0.95f, 2.56f, 0.58f, 3f, -0.69f)
                lineToRelative(0.44f, -1.28f)
                lineToRelative(1.9f, -0.92f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, 0.6f, -3.65f)
                lineTo(8.47f, 2f)
                horizontalLineToRelative(3.03f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 10.5f)
                verticalLineTo(14f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                close()
                moveToRelative(7f, 2.36f)
                curveToRelative(0.35f, -0.12f, 0.67f, -0.32f, 0.94f, -0.6f)
                lineToRelative(3.33f, -3.32f)
                curveToRelative(0.27f, -0.27f, 0.47f, -0.59f, 0.59f, -0.94f)
                horizontalLineTo(10.5f)
                curveTo(9.67f, 9f, 9f, 9.67f, 9f, 10.5f)
                verticalLineToRelative(3.36f)
                close()
            }
        }.build()
        return _NotePin16!!
    }

@Suppress("ObjectPropertyName")
private var _NotePin16: ImageVector? = null
