package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NoteBlank: ImageVector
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
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(156.69f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 14.14f, -5.86f)
                lineToRelative(51.31f, -51.31f)
                arcTo(19.86f, 19.86f, 0f, false, false, 228f, 156.69f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveTo(52f, 52f)
                horizontalLineTo(204f)
                verticalLineToRelative(92f)
                horizontalLineTo(156f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                horizontalLineTo(52f)
                close()
                moveTo(168f, 191f)
                verticalLineTo(168f)
                horizontalLineToRelative(23f)
                close()
            }
        }.build()
        return _NoteBlank!!
    }

@Suppress("ObjectPropertyName")
private var _NoteBlank: ImageVector? = null
