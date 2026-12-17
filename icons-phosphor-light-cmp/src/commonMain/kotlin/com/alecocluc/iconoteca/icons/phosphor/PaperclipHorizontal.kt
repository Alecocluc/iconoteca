package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaperclipHorizontal: ImageVector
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
                moveTo(246f, 128f)
                arcToRelative(54.06f, 54.06f, 0f, false, true, -54f, 54f)
                horizontalLineTo(48f)
                arcToRelative(38f, 38f, 0f, false, true, 0f, -76f)
                horizontalLineTo(192f)
                arcToRelative(22f, 22f, 0f, false, true, 0f, 44f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(192f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                horizontalLineTo(48f)
                arcToRelative(26f, 26f, 0f, false, false, 0f, 52f)
                horizontalLineTo(192f)
                arcToRelative(42f, 42f, 0f, false, false, 0f, -84f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(192f)
                arcTo(54.06f, 54.06f, 0f, false, true, 246f, 128f)
                close()
            }
        }.build()
        return _PaperclipHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _PaperclipHorizontal: ImageVector? = null
