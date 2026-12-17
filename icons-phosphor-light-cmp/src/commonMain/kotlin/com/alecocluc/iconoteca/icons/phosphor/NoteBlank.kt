package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NoteBlank: ImageVector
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
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(156.69f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, -4.1f)
                lineToRelative(51.31f, -51.31f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 4.1f, -9.9f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveTo(46f, 208f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(154f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(50f)
                horizontalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 46f, 208f)
                close()
                moveToRelative(120f, -6.49f)
                verticalLineTo(166f)
                horizontalLineToRelative(35.52f)
                close()
            }
        }.build()
        return _NoteBlank!!
    }

@Suppress("ObjectPropertyName")
private var _NoteBlank: ImageVector? = null
