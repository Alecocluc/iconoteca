package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CursorText: ImageVector
    get() {
        if (_CursorText != null) {
            return _CursorText!!
        }
        _CursorText = ImageVector.Builder(
            name = "CursorText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(160f)
                arcToRelative(36f, 36f, 0f, false, true, -32f, -19.54f)
                arcTo(36f, 36f, 0f, false, true, 96f, 212f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(96f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(132f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(80f)
                arcTo(28f, 28f, 0f, false, false, 96f, 52f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(96f)
                arcToRelative(36f, 36f, 0f, false, true, 32f, 19.54f)
                arcTo(36f, 36f, 0f, false, true, 160f, 44f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(160f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                verticalLineToRelative(44f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(132f)
                verticalLineToRelative(44f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(16f)
                arcTo(4f, 4f, 0f, false, true, 180f, 208f)
                close()
            }
        }.build()
        return _CursorText!!
    }

@Suppress("ObjectPropertyName")
private var _CursorText: ImageVector? = null
