package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NoteBlank: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 160f)
                lineToRelative(-56f, 56f)
                verticalLineTo(160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(156.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 168f, 219.31f)
                lineTo(219.31f, 168f)
                arcTo(15.86f, 15.86f, 0f, false, false, 224f, 156.69f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(48f, 48f)
                horizontalLineTo(208f)
                verticalLineTo(152f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                horizontalLineTo(48f)
                close()
                moveTo(196.69f, 168f)
                lineTo(168f, 196.69f)
                verticalLineTo(168f)
                close()
            }
        }.build()
        return _NoteBlank!!
    }

@Suppress("ObjectPropertyName")
private var _NoteBlank: ImageVector? = null
