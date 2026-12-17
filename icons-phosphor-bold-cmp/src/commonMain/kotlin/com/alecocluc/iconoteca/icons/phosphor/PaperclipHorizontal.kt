package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaperclipHorizontal: ImageVector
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
                moveTo(252f, 128f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, 60f)
                horizontalLineTo(44f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, -80f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(44f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 32f)
                horizontalLineTo(192f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -72f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(192f)
                arcTo(60.07f, 60.07f, 0f, false, true, 252f, 128f)
                close()
            }
        }.build()
        return _PaperclipHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _PaperclipHorizontal: ImageVector? = null
