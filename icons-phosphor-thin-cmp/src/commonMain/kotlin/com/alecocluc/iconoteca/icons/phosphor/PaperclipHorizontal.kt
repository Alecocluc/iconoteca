package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaperclipHorizontal: ImageVector
    get() {
        if (_PaperclipHorizontal != null) {
            return _PaperclipHorizontal!!
        }
        _PaperclipHorizontal = ImageVector.Builder(
            name = "PaperclipHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 128f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 52f)
                horizontalLineTo(48f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, -72f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 56f)
                horizontalLineTo(192f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -88f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(192f)
                arcTo(52.06f, 52.06f, 0f, false, true, 244f, 128f)
                close()
            }
        }.build()
        return _PaperclipHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _PaperclipHorizontal: ImageVector? = null
