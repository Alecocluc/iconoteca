package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NotePin20: ImageVector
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
                horizontalLineToRelative(4.55f)
                arcToRelative(2f, 2f, 0f, false, false, 1.24f, -0.59f)
                lineToRelative(4.62f, -4.62f)
                lineToRelative(0.12f, -0.13f)
                arcToRelative(2f, 2f, 0f, false, false, 0.47f, -1.28f)
                verticalLineTo(5.82f)
                arcTo(3f, 3f, 0f, false, false, 14f, 3f)
                horizontalLineTo(9.46f)
                curveToRelative(0.26f, 0.3f, 0.42f, 0.64f, 0.5f, 1f)
                horizontalLineToRelative(4.19f)
                arcTo(2f, 2f, 0f, false, true, 16f, 6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.18f)
                arcTo(3f, 3f, 0f, false, false, 10f, 13f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.85f)
                arcTo(2f, 2f, 0f, false, true, 4f, 14f)
                verticalLineTo(9.81f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, -0.61f, -0.4f)
                lineTo(3f, 9f)
                close()
                moveTo(13f, 11f)
                horizontalLineToRelative(2.78f)
                arcToRelative(1f, 1f, 0f, false, true, -0.07f, 0.09f)
                lineToRelative(-4.62f, 4.62f)
                lineToRelative(-0.09f, 0.07f)
                verticalLineTo(12.85f)
                arcTo(2f, 2f, 0f, false, true, 13f, 11f)
                close()
                moveTo(8.54f, 3.39f)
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
