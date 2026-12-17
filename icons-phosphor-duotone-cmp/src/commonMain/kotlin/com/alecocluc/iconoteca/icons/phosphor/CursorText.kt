package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CursorText: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 48f)
                verticalLineTo(208f)
                horizontalLineTo(80f)
                verticalLineTo(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                arcToRelative(40f, 40f, 0f, false, true, -32f, -16f)
                arcToRelative(40f, 40f, 0f, false, true, -32f, 16f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(96f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(136f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 96f, 56f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(96f)
                arcToRelative(40f, 40f, 0f, false, true, 32f, 16f)
                arcToRelative(40f, 40f, 0f, false, true, 32f, -16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(160f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(40f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 184f, 208f)
                close()
            }
        }.build()
        return _CursorText!!
    }

@Suppress("ObjectPropertyName")
private var _CursorText: ImageVector? = null
