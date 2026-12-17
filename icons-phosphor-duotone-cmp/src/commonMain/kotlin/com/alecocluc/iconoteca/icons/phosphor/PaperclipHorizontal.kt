package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PaperclipHorizontal: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                arcToRelative(48f, 48f, 0f, false, true, -48f, 48f)
                horizontalLineTo(48f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                horizontalLineTo(80f)
                verticalLineTo(80f)
                horizontalLineTo(192f)
                arcTo(48f, 48f, 0f, false, true, 240f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 128f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, 56f)
                horizontalLineTo(48f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, -80f)
                horizontalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, 48f)
                horizontalLineTo(192f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, -80f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(192f)
                arcTo(56.06f, 56.06f, 0f, false, true, 248f, 128f)
                close()
            }
        }.build()
        return _PaperclipHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _PaperclipHorizontal: ImageVector? = null
