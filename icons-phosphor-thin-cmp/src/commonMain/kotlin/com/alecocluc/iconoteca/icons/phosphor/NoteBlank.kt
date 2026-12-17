package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NoteBlank: ImageVector
    get() {
        if (_NoteBlank != null) {
            return _NoteBlank!!
        }
        _NoteBlank = ImageVector.Builder(
            name = "NoteBlank",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(156.69f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 8.48f, -3.51f)
                lineToRelative(51.32f, -51.32f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 3.51f, -8.48f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveTo(44f, 208f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(156f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(52f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 208f)
                close()
                moveToRelative(120f, -1.66f)
                verticalLineTo(164f)
                horizontalLineToRelative(42.35f)
                close()
            }
        }.build()
        return _NoteBlank!!
    }

@Suppress("ObjectPropertyName")
private var _NoteBlank: ImageVector? = null
