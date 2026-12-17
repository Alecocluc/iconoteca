package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NoteEdit20: ImageVector
    get() {
        if (_NoteEdit20 != null) {
            return _NoteEdit20!!
        }
        _NoteEdit20 = ImageVector.Builder(
            name = "NoteEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 14.18f)
                arcTo(3f, 3f, 0f, false, false, 6f, 17f)
                horizontalLineToRelative(2f)
                lineToRelative(0.06f, -0.35f)
                lineToRelative(0.16f, -0.65f)
                horizontalLineTo(5.85f)
                arcTo(2f, 2f, 0f, false, true, 4f, 14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.18f)
                arcTo(3f, 3f, 0f, false, false, 10f, 7f)
                verticalLineTo(4f)
                horizontalLineToRelative(4.15f)
                arcTo(2f, 2f, 0f, false, true, 16f, 6f)
                verticalLineToRelative(2f)
                curveToRelative(0.34f, -0.01f, 0.68f, 0.03f, 1f, 0.13f)
                verticalLineTo(5.82f)
                arcTo(3f, 3f, 0f, false, false, 14f, 3f)
                horizontalLineTo(9.45f)
                arcToRelative(2f, 2f, 0f, false, false, -1.24f, 0.59f)
                lineTo(3.59f, 8.2f)
                lineToRelative(-0.12f, 0.13f)
                arcTo(2f, 2f, 0f, false, false, 3f, 9.62f)
                verticalLineToRelative(4.56f)
                close()
                moveTo(7f, 9f)
                horizontalLineTo(4.22f)
                arcToRelative(1f, 1f, 0f, false, true, 0.07f, -0.09f)
                lineTo(8.91f, 4.3f)
                lineTo(9f, 4.22f)
                verticalLineTo(7.15f)
                arcTo(2f, 2f, 0f, false, true, 7f, 9f)
                close()
                moveToRelative(2.98f, 5.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _NoteEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _NoteEdit20: ImageVector? = null
