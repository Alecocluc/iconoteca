package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CursorText: ImageVector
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
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveToRelative(-64f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-8f)
                arcToRelative(31.92f, 31.92f, 0f, false, true, -24f, -10.87f)
                arcTo(31.92f, 31.92f, 0f, false, true, 104f, 192f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                arcToRelative(31.92f, 31.92f, 0f, false, true, 24f, 10.87f)
                arcTo(31.92f, 31.92f, 0f, false, true, 152f, 64f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(24f)
                close()
            }
        }.build()
        return _CursorText!!
    }

@Suppress("ObjectPropertyName")
private var _CursorText: ImageVector? = null
