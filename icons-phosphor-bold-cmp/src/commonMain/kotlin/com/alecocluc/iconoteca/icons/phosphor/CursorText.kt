package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CursorText: ImageVector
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
                moveTo(188f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(160f)
                arcToRelative(43.86f, 43.86f, 0f, false, true, -32f, -13.85f)
                arcTo(43.86f, 43.86f, 0f, false, true, 96f, 220f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(140f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 96f, 60f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(96f)
                arcToRelative(43.86f, 43.86f, 0f, false, true, 32f, 13.85f)
                arcTo(43.86f, 43.86f, 0f, false, true, 160f, 36f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(160f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(36f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(140f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(16f)
                arcTo(12f, 12f, 0f, false, true, 188f, 208f)
                close()
            }
        }.build()
        return _CursorText!!
    }

@Suppress("ObjectPropertyName")
private var _CursorText: ImageVector? = null
