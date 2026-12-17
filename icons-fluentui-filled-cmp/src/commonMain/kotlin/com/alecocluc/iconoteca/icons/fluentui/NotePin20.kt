package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NotePin20: ImageVector
    get() {
        if (_NotePin20 != null) {
            return _NotePin20!!
        }
        _NotePin20 = ImageVector.Builder(
            name = "NotePin20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 9.02f)
                verticalLineToRelative(5.16f)
                arcTo(3f, 3f, 0f, false, false, 6f, 17f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4.18f)
                arcToRelative(3f, 3f, 0f, false, true, 2.82f, -2.81f)
                lineTo(13f, 10f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.82f)
                arcTo(3f, 3f, 0f, false, false, 14f, 3f)
                horizontalLineTo(9.46f)
                curveToRelative(0.95f, 1.12f, 0.6f, 2.85f, -0.74f, 3.51f)
                lineToRelative(-1.89f, 0.92f)
                lineToRelative(-0.44f, 1.28f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, -3f, 0.7f)
                lineTo(3f, 9f)
                close()
                moveToRelative(13.54f, 2.63f)
                arcToRelative(2f, 2f, 0f, false, false, 0.36f, -0.65f)
                horizontalLineToRelative(-4.06f)
                arcToRelative(2f, 2f, 0f, false, false, -1.83f, 1.85f)
                lineTo(11f, 13f)
                verticalLineToRelative(3.9f)
                arcToRelative(2f, 2f, 0f, false, false, 0.8f, -0.49f)
                lineToRelative(4.61f, -4.62f)
                lineToRelative(0.13f, -0.14f)
                close()
                moveToRelative(-8f, -8.26f)
                lineTo(6.6f, 1.46f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.4f, 0.4f)
                lineTo(3.4f, 3.51f)
                arcToRelative(1f, 1f, 0f, false, true, -0.57f, 0.5f)
                lineToRelative(-1.1f, 0.39f)
                arcToRelative(1f, 1f, 0f, false, false, -0.39f, 1.65f)
                lineTo(2.3f, 7f)
                lineTo(1f, 8.3f)
                verticalLineTo(9f)
                horizontalLineToRelative(0.7f)
                lineTo(3f, 7.7f)
                lineToRelative(0.95f, 0.95f)
                arcToRelative(1f, 1f, 0f, false, false, 1.65f, -0.38f)
                lineToRelative(0.38f, -1.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.5f, -0.57f)
                lineToRelative(1.65f, -0.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.4f, -2.41f)
                close()
            }
        }.build()
        return _NotePin20!!
    }

@Suppress("ObjectPropertyName")
private var _NotePin20: ImageVector? = null
