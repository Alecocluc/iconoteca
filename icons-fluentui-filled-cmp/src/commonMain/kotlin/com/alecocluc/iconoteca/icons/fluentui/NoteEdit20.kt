package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NoteEdit20: ImageVector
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
                lineToRelative(0.37f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(2.87f, 2.87f, 0f, false, true, 2.9f, -0.7f)
                verticalLineTo(5.81f)
                arcTo(3f, 3f, 0f, false, false, 14f, 3f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4.18f)
                arcToRelative(3f, 3f, 0f, false, true, -2.82f, 2.81f)
                lineTo(7f, 10f)
                horizontalLineTo(3f)
                verticalLineToRelative(4.18f)
                close()
                moveToRelative(0.46f, -5.83f)
                arcTo(2f, 2f, 0f, false, false, 3.1f, 9f)
                horizontalLineToRelative(4.06f)
                arcToRelative(2f, 2f, 0f, false, false, 1.83f, -1.85f)
                lineTo(9f, 7f)
                verticalLineTo(3.1f)
                arcToRelative(2f, 2f, 0f, false, false, -0.8f, 0.49f)
                lineTo(3.6f, 8.2f)
                lineToRelative(-0.13f, 0.14f)
                close()
                moveToRelative(6.52f, 6.03f)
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
